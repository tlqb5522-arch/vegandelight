package net.player005.vegandelightfabric;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import net.minecraft.world.level.storage.loot.entries.NestedLootTable;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import java.util.Map;
import vectorwing.farmersdelight.common.registry.ModBiomeModifiers;

// Bản port 26.3 (Fabric): gộp common + fabric thành một mod. Bỏ hệ thống nhãn chay/mặn và thư viện Recipe Modification
// (nguyên liệu thay thế làm bằng tag: Sữa đậu nành trong c:drinks/milk, Đậu phụ non và Sốt táo trong c:eggs...),
// bỏ chất lỏng đặt được (Sữa đậu nành, Sốt táo chỉ còn là đồ uống / đồ ăn), bỏ trao đổi với dân làng (26.3 chuyển sang dữ liệu).
public class VeganDelightMod implements ModInitializer {
    public static final String modID = "vegandelight";

    public static final ResourceKey<CreativeModeTab> VEGAN_ITEMS_KEY = ResourceKey.create(Registries.CREATIVE_MODE_TAB, id("vegan_ingredients"));
    private static final ResourceKey<PlacedFeature> PATCH_WILD_SOYBEAN = ResourceKey.create(Registries.PLACED_FEATURE, id("patch_wild_soybean"));

    // Rương vanilla -> bảng loot thêm của mod
    private static final Map<ResourceKey<LootTable>, String> CHEST_LOOT = Map.ofEntries(
            Map.entry(BuiltInLootTables.ABANDONED_MINESHAFT, "vd_abandoned_mineshaft"),
            Map.entry(BuiltInLootTables.BASTION_HOGLIN_STABLE, "vd_bastion_hoglin_stable"),
            Map.entry(BuiltInLootTables.PILLAGER_OUTPOST, "vd_pillager_outpost"),
            Map.entry(BuiltInLootTables.SHIPWRECK_SUPPLY, "vd_shipwreck_supply"),
            Map.entry(BuiltInLootTables.SIMPLE_DUNGEON, "vd_simple_dungeon"),
            Map.entry(BuiltInLootTables.VILLAGE_BUTCHER, "vd_village_butcher"),
            Map.entry(BuiltInLootTables.VILLAGE_DESERT_HOUSE, "vd_village_desert_house"),
            Map.entry(BuiltInLootTables.VILLAGE_PLAINS_HOUSE, "vd_village_plains_house"),
            Map.entry(BuiltInLootTables.VILLAGE_SAVANNA_HOUSE, "vd_village_savanna_house"),
            Map.entry(BuiltInLootTables.VILLAGE_SNOWY_HOUSE, "vd_village_snowy_house"),
            Map.entry(BuiltInLootTables.VILLAGE_TAIGA_HOUSE, "vd_village_taiga_house"));

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(modID, path);
    }

    @Override
    public void onInitialize() {
        VeganBlocks.initialize();
        VeganItems.initialize();
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, VEGAN_ITEMS_KEY, FabricCreativeModeTab.builder()
                .title(Component.translatable("itemGroup.vegan_delight"))
                .icon(() -> new ItemStack(VeganItems.SMOKED_TOFISH_ROLL))
                .displayItems((parameters, output) -> {
                    output.accept(VeganBlocks.SOYBEAN_BAG);
                    output.accept(VeganBlocks.WILD_SOYBEAN);
                    VeganItems.ALL.forEach(output::accept);
                })
                .build());

        // Đậu nành dại mọc ở vùng ôn hoà (như bản gốc: nhiệt độ 0,4 - 0,9), không mọc dưới lòng đất
        BiomeModifications.addFeature(new ModBiomeModifiers.FDBiomeSelector(0.4F, 0.9F, BiomeTags.IS_OVERWORLD, null),
                GenerationStep.Decoration.VEGETAL_DECORATION, PATCH_WILD_SOYBEAN);

        LootTableEvents.MODIFY.register((key, table, source, registries) -> {
            String extra = CHEST_LOOT.get(key);
            if (extra != null && source.isBuiltin()) {
                table.withPool(LootPool.lootPool().add(reference(registries, extra)));
            }
        });
    }

    // Giống cách Farmer's Delight 26.3 thêm bảng loot của nó vào rương vanilla
    private static LootPoolEntryContainer reference(HolderLookup.Provider registries, String name) {
        return NestedLootTable.lootTableReference(registries.getOrThrow(ResourceKey.create(Registries.LOOT_TABLE, id("chests/" + name)))).build();
    }
}
