package net.player005.vegandelightfabric;

import java.util.function.Function;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.FlowerPotBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import vectorwing.farmersdelight.common.block.WildCropBlock;

public final class VeganBlocks {
    private VeganBlocks() {
    }

    public static final Block SOYBEAN_CROP = register("soybean_crop", props -> new CropBlock(props) {
        @Override
        protected ItemLike getBaseSeedId() {
            return VeganItems.SOYBEAN;
        }
    }, BlockBehaviour.Properties.ofFullCopy(Blocks.WHEAT), false);

    public static final Block WILD_SOYBEAN = register("wild_soybean",
            props -> new WildCropBlock(MobEffects.STRENGTH, 12, props), BlockBehaviour.Properties.ofFullCopy(Blocks.ALLIUM), true);

    public static final Block POTTED_WILD_SOYBEAN = register("potted_wild_soybean",
            props -> new FlowerPotBlock(WILD_SOYBEAN, props), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_ALLIUM), false);

    public static final Block SOYBEAN_BAG = register("soybean_bag",
            Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.white()), true);

    private static Block register(String name, Function<BlockBehaviour.Properties, Block> factory, BlockBehaviour.Properties properties, boolean item) {
        ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, VeganDelightMod.id(name));
        Block block = Registry.register(BuiltInRegistries.BLOCK, key, factory.apply(properties.setId(key)));
        if (item) {
            ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, VeganDelightMod.id(name));
            Item.Properties itemProps = new Item.Properties().setId(itemKey).useBlockDescriptionPrefix();
            if (name.equals("wild_soybean")) {
                itemProps.compostable(net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders.COMPOSTABLE_MEDIUM);
            }
            Registry.register(BuiltInRegistries.ITEM, itemKey, new BlockItem(block, itemProps));
        }
        return block;
    }

    static void initialize() {
    }
}
