package ladysnake.blast.common.init;

import ladysnake.blast.common.references.BlastBlockItemIds;
import ladysnake.blast.common.world.level.block.*;
import moriyashiine.strawberrylib.api.module.SLibRegistries;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

import java.util.function.Function;

import static net.minecraft.world.level.block.state.BlockBehaviour.Properties.of;
import static net.minecraft.world.level.block.state.BlockBehaviour.Properties.ofFullCopy;

public class BlastBlocks {
    public static final Block GUNPOWDER_BLOCK = registerBlock(BlastBlockItemIds.GUNPOWDER_BLOCK, GunpowderBlock::new, of().mapColor(MapColor.DYE_TO_DEFAULT_COLOR.black()).strength(0.5F, 0.5f).sound(BlockSoundSets.SAND), CreativeModeTabs.BUILDING_BLOCKS);
    public static final Block STRIPMINER = registerBlock(BlastBlockItemIds.STRIPMINER, properties -> new StripminerBlock(properties, BlastEntityTypes.STRIPMINER), of().strength(2.5f, 2.5f).sound(BlockSoundSets.WOOD).noOcclusion(), CreativeModeTabs.REDSTONE_BLOCKS);
    public static final Block COLD_DIGGER = registerBlock(BlastBlockItemIds.COLD_DIGGER, properties -> new StripminerBlock(properties, BlastEntityTypes.COLD_DIGGER), of().strength(2.5f, 2.5f).sound(BlockSoundSets.WOOD).noOcclusion(), CreativeModeTabs.REDSTONE_BLOCKS);
    public static final Block BONESBURRIER = registerBlock(BlastBlockItemIds.BONESBURRIER, BonesburrierBlock::new, ofFullCopy(Blocks.BONE_BLOCK), CreativeModeTabs.REDSTONE_BLOCKS);
    public static final Block REMOTE_DETONATOR = registerBlock(BlastBlockItemIds.REMOTE_DETONATOR, RemoteDetonatorBlock::new, of().strength(2.5f, 2.5f).sound(BlockSoundSets.LANTERN).noOcclusion(), CreativeModeTabs.REDSTONE_BLOCKS);
    public static final Block DRY_ICE = registerBlock(BlastBlockItemIds.DRY_ICE, DryIceBlock::new, of().mapColor(MapColor.COLOR_LIGHT_GRAY).friction(0.98F).strength(0.5F).sound(BlockSoundSets.GLASS).noOcclusion(), CreativeModeTabs.BUILDING_BLOCKS);
    public static final Block FOLLY_RED_PAINT = registerBlock(BlastBlockItemIds.FOLLY_RED_PAINT, properties -> new FollyRedPaintBlock(properties, true), ofFullCopy(Blocks.HONEY_BLOCK).randomTicks().strength(0.2f).mapColor(MapColor.FIRE), CreativeModeTabs.BUILDING_BLOCKS);
    public static final Block FRESH_FOLLY_RED_PAINT = registerBlock(BlastBlockItemIds.FRESH_FOLLY_RED_PAINT, properties -> new FollyRedPaintBlock(properties, false), ofFullCopy(Blocks.HONEY_BLOCK).strength(0.2f).mapColor(MapColor.FIRE), CreativeModeTabs.BUILDING_BLOCKS);
    public static final Block DRIED_FOLLY_RED_PAINT = registerBlock(BlastBlockItemIds.DRIED_FOLLY_RED_PAINT, properties -> new FollyRedPaintBlock(properties, true), of().mapColor(MapColor.FIRE).strength(0.4f).sound(BlockSoundSets.DRIPSTONE_BLOCK).mapColor(MapColor.FIRE), CreativeModeTabs.BUILDING_BLOCKS);

    private static Block registerBlock(BlockItemId id, Function<BlockBehaviour.Properties, Block> factory, BlockBehaviour.Properties properties, ResourceKey<CreativeModeTab> key) {
        Block block = SLibRegistries.registerBlock(id, factory, properties);
        BlastItems.register(id.item(), itemProperties -> new BlockItem(block, itemProperties), new Item.Properties().useBlockDescriptionPrefix(), key);
        return block;
    }

    public static void init() {
    }
}
