package dev.blueclient.client.modules;

import java.util.ArrayList;
import java.util.List;

/**
 * Names shown by the ClickGUI. These entries are intentionally UI-only until
 * an actual feature implementation is attached to each module.
 */
public final class ModuleCatalog {
    private ModuleCatalog() {}

    public static final class ModuleEntry {
        private final String name;
        private boolean enabled;

        public ModuleEntry(String name) {
            this.name = name;
        }

        public String name() { return name; }
        public boolean enabled() { return enabled; }
        public void setEnabled(boolean enabled) { this.enabled = enabled; }
        public void toggle() { this.enabled = !this.enabled; }
    }

    public static final class Category {
        private final String name;
        private final List<ModuleEntry> modules;

        private Category(String name, String... moduleNames) {
            this.name = name;
            this.modules = new ArrayList<>(moduleNames.length);
            for (String moduleName : moduleNames) {
                this.modules.add(new ModuleEntry(moduleName));
            }
        }

        public String name() { return name; }
        public List<ModuleEntry> modules() { return modules; }
    }

    public static List<Category> create() {
        return List.of(
            new Category("Base Hunt",
                "Light ESP", "Rotated Deepslate ESP", "Kelp ESP", "Dripstone ESP", "Cluster Finder",
                "Hole ESP", "Tunnel ESP", "Stairs ESP", "One by One Holes", "Covered Hole",
                "Cave Disturbance Detector", "Bedrock Void ESP", "Piston ESP", "Sweet Berry ESP",
                "Vine ESP", "Beehive ESP", "Netherite Finder", "Storage ESP", "Advanced Stash Finder",
                "Stash Finder", "Fake Stash ESP", "Collectible ESP", "Pot ESP", "Advanced Item ESP",
                "Item ESP", "Block ESP", "Block Notifier", "Spawner Notifier", "Spawner Beam",
                "Activated Spawner Detector", "Chunk Finder", "Sus Chunk Finder", "Base Finder",
                "Base Chunk Finder", "Newer New Chunks", "Natural Chunks", "Special Chunks",
                "Player Chunks", "RTP Base Finder", "RTP End Base Finder", "RTP Nether Base Finder",
                "Tunnel Base Finder", "Premium Tunnel Base Finder", "Portal Pattern Finder", "Light Finder",
                "Player ESP", "Player Finder", "Online Player Activity Detector", "Player Detection",
                "Alarms", "Invis ESP", "Villager ESP", "Mob Gear ESP", "Llama ESP", "Pillager ESP",
                "Wandering ESP", "Drowned Trident ESP", "Tracers"
            ),
            new Category("Combat",
                "KillAura", "CrystalAura", "AnchorAura", "BedAura", "AutoTotem", "AutoArmor",
                "AutoWeapon", "TriggerBot", "AimAssist", "Criticals", "AutoCrystal", "AutoTrap",
                "Surround", "SelfTrap", "HoleFiller", "AutoWeb", "AutoXP", "AutoGapple", "AutoPearl",
                "AutoPotion", "Hitbox", "ReachDisplay", "TotemCounter", "CrystalCounter", "CombatLog"
            ),
            new Category("Movement",
                "Sprint", "AutoJump", "Step", "SafeWalk", "NoSlow", "Speed", "Fly", "LongJump",
                "HighJump", "Jesus", "Spider", "FastFall", "FastSwim", "Dolphin", "InventoryMove",
                "GuiMove", "AutoWalk", "ElytraFly", "ElytraBoost", "NoFall", "Parkour", "Strafe",
                "EntityControl", "BoatFly", "AntiWeb"
            ),
            new Category("Render",
                "Fullbright", "Xray", "CaveFinder", "Breadcrumbs", "Nametags", "ItemESP", "MobESP",
                "ProjectileESP", "PearlESP", "CrystalESP", "ArrowESP", "Trajectory", "BlockOverlay",
                "BlockSelection", "StorageLabels", "EntityOwner", "DirectionHUD", "CoordinatesHUD",
                "ArmorHUD", "PotionHUD", "InventoryHUD", "Radar", "Waypoints", "BreadcrumbTrail", "Fog"
            ),
            new Category("Player",
                "AutoEat", "AutoFish", "AutoTool", "AutoMine", "AutoFarm", "AutoReplant", "AutoShear",
                "AutoBreed", "AutoHarvest", "AutoRefill", "AutoStack", "InventoryCleaner", "InventorySorter",
                "HotbarManager", "FastPlace", "FastBreak", "MultiTask", "AutoRespawn", "AutoReconnect",
                "AntiAFK", "AutoGG", "ChatSuffix", "MessageFilter", "AutoAccept", "PlayerWarnings"
            ),
            new Category("World",
                "Nuker", "VeinMiner", "Excavator", "TreeCutter", "AutoBuild", "Schematica", "LitematicaHelper",
                "Scaffold", "Tower", "Bridge", "AutoBridge", "AutoLadder", "AutoBucket", "AutoWater",
                "AutoFarmBuild", "WorldBorder", "BiomeFinder", "StructureFinder", "OreHighlighter",
                "BlockCounter", "ChunkBorders", "LightLevel", "SpawnOverlay", "PortalHelper", "WorldTime"
            ),
            new Category("Utilities",
                "ClickGUI", "HUDEditor", "ModuleList", "KeybindManager", "ConfigManager", "ThemeManager",
                "ColorManager", "SoundManager", "NotificationManager", "FriendManager", "EnemyManager",
                "TargetManager", "CommandManager", "WaypointManager", "MacroManager", "ProfileManager",
                "PerformanceMonitor", "MemoryMonitor", "PingDisplay", "TPSDisplay", "PacketMonitor",
                "EntityCounter", "SessionStats", "ScreenshotManager", "ClientInfo"
            )
        );
    }
}
