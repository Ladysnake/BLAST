package ladysnake.blast.client;

import ladysnake.blast.client.particle.ConfettiParticle;
import ladysnake.blast.client.particle.DryIceParticle;
import ladysnake.blast.client.particle.FollyRedPaintParticle;
import ladysnake.blast.client.renderer.entity.AmethystShardRenderer;
import ladysnake.blast.client.renderer.entity.BlastBlockEntityRenderer;
import ladysnake.blast.client.renderer.entity.IcicleRenderer;
import ladysnake.blast.common.init.BlastBlocks;
import ladysnake.blast.common.init.BlastEntityTypes;
import ladysnake.blast.common.init.BlastParticleTypes;
import ladysnake.blast.common.world.entity.item.ColdDigger;
import ladysnake.blast.common.world.entity.item.Stripminer;
import ladysnake.blast.common.world.entity.projectile.throwableitemprojectile.Bomb;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.state.BlockState;

import java.util.function.Function;

import static moriyashiine.strawberrylib.api.module.SLibClientRegistries.registerEntityRenderer;

@Environment(EnvType.CLIENT)
public class BlastClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        initRenderers();
        initParticles();
    }

    private void initRenderers() {
        registerEntityRenderer(BlastEntityTypes.BOMB, ThrownItemRenderer::new);
        registerEntityRenderer(BlastEntityTypes.TRIGGER_BOMB, ThrownItemRenderer::new);
        registerEntityRenderer(BlastEntityTypes.GOLDEN_BOMB, ThrownItemRenderer::new);
        registerEntityRenderer(BlastEntityTypes.GOLDEN_TRIGGER_BOMB, ThrownItemRenderer::new);
        registerEntityRenderer(BlastEntityTypes.DIAMOND_BOMB, ThrownItemRenderer::new);
        registerEntityRenderer(BlastEntityTypes.DIAMOND_TRIGGER_BOMB, ThrownItemRenderer::new);
        registerEntityRenderer(BlastEntityTypes.NAVAL_MINE, ThrownItemRenderer::new);
        registerEntityRenderer(BlastEntityTypes.CONFETTI_BOMB, ThrownItemRenderer::new);
        registerEntityRenderer(BlastEntityTypes.CONFETTI_TRIGGER_BOMB, ThrownItemRenderer::new);
        registerEntityRenderer(BlastEntityTypes.DIRT_BOMB, ThrownItemRenderer::new);
        registerEntityRenderer(BlastEntityTypes.DIRT_TRIGGER_BOMB, ThrownItemRenderer::new);
        registerEntityRenderer(BlastEntityTypes.PEARL_BOMB, ThrownItemRenderer::new);
        registerEntityRenderer(BlastEntityTypes.PEARL_TRIGGER_BOMB, ThrownItemRenderer::new);
        registerEntityRenderer(BlastEntityTypes.SLIME_BOMB, ThrownItemRenderer::new);
        registerEntityRenderer(BlastEntityTypes.SLIME_TRIGGER_BOMB, ThrownItemRenderer::new);
        registerEntityRenderer(BlastEntityTypes.AMETHYST_BOMB, ThrownItemRenderer::new);
        registerEntityRenderer(BlastEntityTypes.AMETHYST_TRIGGER_BOMB, ThrownItemRenderer::new);
        registerEntityRenderer(BlastEntityTypes.FROST_BOMB, ThrownItemRenderer::new);
        registerEntityRenderer(BlastEntityTypes.FROST_TRIGGER_BOMB, ThrownItemRenderer::new);
        registerEntityRenderer(BlastEntityTypes.PIPE_BOMB, ThrownItemRenderer::new);

        registerBlockEntityRenderer(BlastEntityTypes.GUNPOWDER_BLOCK, _ -> BlastBlocks.GUNPOWDER_BLOCK.defaultBlockState());
        registerBlockEntityRenderer(BlastEntityTypes.STRIPMINER, Stripminer::getState);
        registerBlockEntityRenderer(BlastEntityTypes.COLD_DIGGER, ColdDigger::getState);
        registerBlockEntityRenderer(BlastEntityTypes.BONESBURRIER, _ -> BlastBlocks.BONESBURRIER.defaultBlockState());

        registerEntityRenderer(BlastEntityTypes.AMETHYST_SHARD, AmethystShardRenderer::new);
        registerEntityRenderer(BlastEntityTypes.ICICLE, IcicleRenderer::new);
    }

    private void initParticles() {
        ParticleProviderRegistry.getInstance().register(BlastParticleTypes.CONFETTI, ConfettiParticle.Provider::new);
        ParticleProviderRegistry.getInstance().register(BlastParticleTypes.DRY_ICE, DryIceParticle.Provider::new);
        ParticleProviderRegistry.getInstance().register(BlastParticleTypes.DRIPPING_FOLLY_RED_PAINT_DROP, FollyRedPaintParticle.DrippingProvider::new);
        ParticleProviderRegistry.getInstance().register(BlastParticleTypes.FALLING_FOLLY_RED_PAINT_DROP, FollyRedPaintParticle.FallingProvider::new);
        ParticleProviderRegistry.getInstance().register(BlastParticleTypes.LANDING_FOLLY_RED_PAINT_DROP, FollyRedPaintParticle.LandingProvider::new);
    }

    private static <T extends Bomb> void registerBlockEntityRenderer(EntityType<T> type, Function<T, BlockState> stateGetter) {
        registerEntityRenderer(type, ctx -> new BlastBlockEntityRenderer<>(ctx, stateGetter));
    }
}
