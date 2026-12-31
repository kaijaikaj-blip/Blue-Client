package dev.blueclient.client.gui;

import dev.blueclient.client.modules.ModuleCatalog;
import dev.blueclient.client.modules.ModuleCatalog.Category;
import dev.blueclient.client.modules.ModuleCatalog.ModuleEntry;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import com.mojang.blaze3d.platform.InputConstants;

import java.util.List;

/** Dark, three-column ClickGUI inspired by the user's reference image. */
public final class ClickGuiScreen extends Screen {
    private static final int PANEL_BG = 0xF10B0E14;
    private static final int PANEL_EDGE = 0xFF303847;
    private static final int PANEL_INNER = 0xE911151E;
    private static final int TEXT = 0xFFE7ECF5;
    private static final int MUTED = 0xFF8C96A8;
    private static final int BLUE = 0xFF318BFF;
    private static final int BLUE_DARK = 0xFF1A4E89;
    private static final int ROW = 0xFF151B25;
    private static final int ROW_HOVER = 0xFF1D2735;

    private final List<Category> categories = ModuleCatalog.create();
    private int selectedCategory;
    private ModuleEntry selectedModule;
    private int scrollOffset;
    private boolean showNotifications = true;
    private boolean showHudIndicator = true;

    private int panelX, panelY, panelW, panelH;
    private int leftX, leftW, listX, listW, detailsX, detailsW;
    private int contentY, contentBottom;
    private static final int ROW_HEIGHT = 29;

    public ClickGuiScreen() {
        super(Component.literal("Blue Client"));
        selectedModule = categories.get(0).modules().get(0);
    }

    @Override
    protected void init() {
        panelW = Math.min(900, this.width - 28);
        panelH = Math.min(520, this.height - 28);
        panelX = (this.width - panelW) / 2;
        panelY = (this.height - panelH) / 2;

        leftX = panelX + 16;
        leftW = 154;
        listX = leftX + leftW + 12;
        listW = Math.max(245, panelW - 154 - 250 - 52);
        detailsX = listX + listW + 12;
        detailsW = panelX + panelW - 16 - detailsX;
        contentY = panelY + 92;
        contentBottom = panelY + panelH - 18;
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
        super.extractRenderState(graphics, mouseX, mouseY, delta);
        super.extractBackground(graphics, mouseX, mouseY, delta);

        // Main shell and top bar.
        graphics.fill(panelX, panelY, panelX + panelW, panelY + panelH, PANEL_BG);
        graphics.outline(panelX, panelY, panelW, panelH, PANEL_EDGE);
        graphics.fill(panelX + 1, panelY + 1, panelX + panelW - 1, panelY + 43, 0xFF111722);
        graphics.fill(panelX + 14, panelY + 42, panelX + panelW - 14, panelY + 43, 0xFF273142);

        graphics.fill(panelX + 17, panelY + 14, panelX + 33, panelY + 30, BLUE);
        graphics.text(this.font, "B", panelX + 21, panelY + 17, 0xFFFFFFFF, true);
        graphics.text(this.font, "BLUE CLIENT", panelX + 42, panelY + 12, TEXT, true);
        graphics.text(this.font, "CLIENT MENU  /  26.3", panelX + 42, panelY + 25, MUTED, false);
        drawPill(graphics, panelX + panelW - 119, panelY + 14, "RIGHT CTRL", BLUE_DARK);

        // Column cards.
        graphics.fill(leftX, panelY + 54, leftX + leftW, contentBottom, PANEL_INNER);
        graphics.outline(leftX, panelY + 54, leftW, contentBottom - panelY - 54, 0xFF252D3A);
        graphics.fill(listX, panelY + 54, listX + listW, contentBottom, PANEL_INNER);
        graphics.outline(listX, panelY + 54, listW, contentBottom - panelY - 54, 0xFF252D3A);
        graphics.fill(detailsX, panelY + 54, detailsX + detailsW, contentBottom, PANEL_INNER);
        graphics.outline(detailsX, panelY + 54, detailsW, contentBottom - panelY - 54, 0xFF252D3A);

        drawSidebar(graphics, mouseX, mouseY);
        drawModuleList(graphics, mouseX, mouseY);
        drawDetails(graphics);

        graphics.text(this.font, "ESC  close", panelX + panelW - 72, panelY + panelH - 12, MUTED, false);
    }

    private void drawSidebar(GuiGraphicsExtractor graphics, int mouseX, int mouseY) {
        graphics.text(this.font, "CATEGORIES", leftX + 11, panelY + 65, MUTED, false);
        int y = panelY + 84;
        for (int i = 0; i < categories.size(); i++) {
            Category category = categories.get(i);
            boolean active = i == selectedCategory;
            boolean hovered = inside(mouseX, mouseY, leftX + 7, y, leftW - 14, 28);
            int bg = active ? 0xFF1B3454 : (hovered ? ROW_HOVER : 0x00000000);
            if (bg != 0) graphics.fill(leftX + 7, y, leftX + leftW - 7, y + 25, bg);
            if (active) graphics.fill(leftX + 7, y + 3, leftX + 10, y + 22, BLUE);
            graphics.text(this.font, category.name(), leftX + 17, y + 8, active ? TEXT : 0xFFB9C2D0, false);
            graphics.text(this.font, String.valueOf(category.modules().size()), leftX + leftW - 25, y + 8, MUTED, false);
            y += 32;
        }
        int footerY = contentBottom - 40;
        graphics.fill(leftX + 8, footerY, leftX + leftW - 8, footerY + 1, 0xFF273142);
        graphics.text(this.font, "PROFILE", leftX + 12, footerY + 10, MUTED, false);
        graphics.text(this.font, "Default", leftX + 12, footerY + 23, TEXT, false);
    }

    private void drawModuleList(GuiGraphicsExtractor graphics, int mouseX, int mouseY) {
        Category category = categories.get(selectedCategory);
        graphics.text(this.font, category.name().toUpperCase(), listX + 12, panelY + 65, TEXT, true);
        graphics.text(this.font, category.modules().size() + " modules", listX + 12, panelY + 78, MUTED, false);

        // Search-style header matching the reference design. Search input can be added separately.
        int searchX = listX + listW - 126;
        graphics.fill(searchX, panelY + 61, listX + listW - 10, panelY + 81, 0xFF0B111A);
        graphics.outline(searchX, panelY + 61, 116, 20, 0xFF2B3748);
        graphics.text(this.font, "Search modules...", searchX + 8, panelY + 67, 0xFF778397, false);

        int rowsTop = panelY + 100;
        int availableHeight = contentBottom - rowsTop - 8;
        int visibleRows = Math.max(1, availableHeight / ROW_HEIGHT);
        List<ModuleEntry> modules = category.modules();
        int maxOffset = Math.max(0, modules.size() - visibleRows);
        scrollOffset = Math.min(scrollOffset, maxOffset);

        for (int row = 0; row < visibleRows; row++) {
            int index = scrollOffset + row;
            if (index >= modules.size()) break;
            ModuleEntry module = modules.get(index);
            int y = rowsTop + row * ROW_HEIGHT;
            boolean hovered = inside(mouseX, mouseY, listX + 8, y, listW - 16, ROW_HEIGHT - 3);
            boolean selected = module == selectedModule;
            int background = selected ? 0xFF1A2B40 : (hovered ? ROW_HOVER : ROW);
            graphics.fill(listX + 8, y, listX + listW - 8, y + ROW_HEIGHT - 3, background);
            if (selected) graphics.fill(listX + 8, y + 4, listX + 10, y + ROW_HEIGHT - 7, BLUE);
            graphics.text(this.font, module.name(), listX + 17, y + 6, TEXT, false);
            graphics.text(this.font, "Settings  ›", listX + listW - 92, y + 7, MUTED, false);
            drawSwitch(graphics, listX + listW - 48, y + 6, module.enabled());
        }

        if (modules.size() > visibleRows) {
            String scrollText = (scrollOffset + 1) + "-" + Math.min(scrollOffset + visibleRows, modules.size()) + " / " + modules.size();
            graphics.text(this.font, scrollText, listX + 12, contentBottom - 12, MUTED, false);
        }
    }

    private void drawDetails(GuiGraphicsExtractor graphics) {
        graphics.text(this.font, "MODULE SETTINGS", detailsX + 12, panelY + 65, MUTED, false);
        if (selectedModule == null) {
            graphics.text(this.font, "Select a module", detailsX + 12, panelY + 96, TEXT, false);
            return;
        }

        graphics.text(this.font, selectedModule.name(), detailsX + 12, panelY + 91, TEXT, true);
        graphics.fill(detailsX + 12, panelY + 111, detailsX + 42, panelY + 113, BLUE);
        graphics.text(this.font, "GENERAL", detailsX + 12, panelY + 129, MUTED, false);

        drawSettingRow(graphics, "Enabled", selectedModule.enabled(), detailsX + 12, panelY + 148);
        drawSettingRow(graphics, "Show HUD indicator", showHudIndicator, detailsX + 12, panelY + 183);
        drawSettingRow(graphics, "Notifications", showNotifications, detailsX + 12, panelY + 218);

        int noteY = panelY + 280;
        graphics.fill(detailsX + 12, noteY, detailsX + detailsW - 12, noteY + 1, 0xFF273142);
        graphics.text(this.font, "ABOUT", detailsX + 12, noteY + 13, MUTED, false);
        graphics.text(this.font, "This is the GUI foundation.", detailsX + 12, noteY + 31, 0xFFB9C2D0, false);
        graphics.text(this.font, "Feature logic is not connected", detailsX + 12, noteY + 44, 0xFFB9C2D0, false);
        graphics.text(this.font, "to these switches yet.", detailsX + 12, noteY + 57, 0xFFB9C2D0, false);
        graphics.text(this.font, "Add implementations next.", detailsX + 12, noteY + 79, BLUE, false);
    }

    private void drawSettingRow(GuiGraphicsExtractor graphics, String label, boolean enabled, int x, int y) {
        graphics.text(this.font, label, x, y + 5, 0xFFD0D7E2, false);
        drawSwitch(graphics, detailsX + detailsW - 48, y + 1, enabled);
    }

    private void drawSwitch(GuiGraphicsExtractor graphics, int x, int y, boolean enabled) {
        int track = enabled ? BLUE_DARK : 0xFF343D4B;
        graphics.fill(x, y, x + 34, y + 16, track);
        graphics.outline(x, y, 34, 16, enabled ? BLUE : 0xFF465164);
        int knobX = enabled ? x + 20 : x + 3;
        graphics.fill(knobX, y + 3, knobX + 11, y + 13, enabled ? 0xFFFFFFFF : 0xFFB3BDCC);
    }

    private void drawPill(GuiGraphicsExtractor graphics, int x, int y, String label, int color) {
        int w = this.font.width(label) + 16;
        graphics.fill(x, y, x + w, y + 18, color);
        graphics.text(this.font, label, x + 8, y + 5, 0xFFFFFFFF, false);
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (event.buttonInfo().button() != InputConstants.MOUSE_BUTTON_LEFT) {
            return super.mouseClicked(event, doubleClick);
        }

        int mouseX = (int) event.x();
        int mouseY = (int) event.y();

        // Category navigation.
        int categoryY = panelY + 84;
        for (int i = 0; i < categories.size(); i++) {
            if (inside(mouseX, mouseY, leftX + 7, categoryY, leftW - 14, 28)) {
                selectedCategory = i;
                scrollOffset = 0;
                selectedModule = categories.get(i).modules().isEmpty() ? null : categories.get(i).modules().get(0);
                return true;
            }
            categoryY += 32;
        }

        // Module rows and their switches.
        Category category = categories.get(selectedCategory);
        int rowsTop = panelY + 100;
        int availableHeight = contentBottom - rowsTop - 8;
        int visibleRows = Math.max(1, availableHeight / ROW_HEIGHT);
        for (int row = 0; row < visibleRows; row++) {
            int index = scrollOffset + row;
            if (index >= category.modules().size()) break;
            int y = rowsTop + row * ROW_HEIGHT;
            if (inside(mouseX, mouseY, listX + 8, y, listW - 16, ROW_HEIGHT - 3)) {
                ModuleEntry module = category.modules().get(index);
                selectedModule = module;
                if (mouseX >= listX + listW - 54) {
                    module.toggle();
                }
                return true;
            }
        }

        // Settings switches.
        if (selectedModule != null) {
            if (inside(mouseX, mouseY, detailsX + 8, panelY + 146, detailsW - 16, 27)) {
                selectedModule.toggle();
                return true;
            }
            if (inside(mouseX, mouseY, detailsX + 8, panelY + 181, detailsW - 16, 27)) {
                showHudIndicator = !showHudIndicator;
                return true;
            }
            if (inside(mouseX, mouseY, detailsX + 8, panelY + 216, detailsW - 16, 27)) {
                showNotifications = !showNotifications;
                return true;
            }
        }

        return true;
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        if (inside(mouseX, mouseY, listX, panelY + 92, listW, contentBottom - panelY - 92)) {
            int rowsTop = panelY + 100;
            int visibleRows = Math.max(1, (contentBottom - rowsTop - 8) / ROW_HEIGHT);
            int max = Math.max(0, categories.get(selectedCategory).modules().size() - visibleRows);
            scrollOffset = Math.max(0, Math.min(max, scrollOffset - (int) Math.signum(verticalAmount) * 3));
            return true;
        }
        return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return true;
    }

    private static boolean inside(double mouseX, double mouseY, int x, int y, int w, int h) {
        return mouseX >= x && mouseX < x + w && mouseY >= y && mouseY < y + h;
    }
}
