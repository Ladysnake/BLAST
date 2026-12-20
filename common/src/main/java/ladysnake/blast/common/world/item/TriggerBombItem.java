package ladysnake.blast.common.world.item;

import ladysnake.blast.common.world.entity.projectile.throwableitemprojectile.TriggerBomb;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class TriggerBombItem<T extends TriggerBomb> extends BombItem<T> {
    public TriggerBombItem(Properties properties, EntityType<T> type) {
        super(properties, type);
    }

    @Override
    protected void playSoundEffects(Level level, Player player) {
        level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.STONE_PRESSURE_PLATE_CLICK_OFF, SoundSource.NEUTRAL, 0.8F, 0.5F);
    }
}
