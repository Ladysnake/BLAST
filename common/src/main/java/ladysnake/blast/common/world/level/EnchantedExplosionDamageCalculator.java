package ladysnake.blast.common.world.level;

import ladysnake.blast.common.Blast;
import ladysnake.blast.common.init.BlastDataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemInstance;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;

public class EnchantedExplosionDamageCalculator extends CustomExplosionDamageCalculator {
    private static final Identifier PLACEHOLDER_ID = Blast.id("empty");
    private static final Identifier ENCHANCEMENT_EMPTY = Identifier.fromNamespaceAndPath("enchancement", "empty");

    private final ResourceKey<Enchantment> enchantment;
    private final int enchantmentLevel;

    public EnchantedExplosionDamageCalculator(ResourceKey<Enchantment> enchantment, int enchantmentLevel) {
        this.enchantment = enchantment;
        this.enchantmentLevel = enchantmentLevel;
    }

    @Override
    public ItemStack getBreakTool(ServerLevel level) {
        ItemStack stack = Items.NETHERITE_PICKAXE.getDefaultInstance();
        level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).get(enchantment).ifPresent(holder -> {
            if (holder.is(ENCHANCEMENT_EMPTY)) {
                stack.set(BlastDataComponents.FAKE_ENCHANTMENT_ID, enchantment.identifier());
                stack.set(BlastDataComponents.FAKE_ENCHANTMENT_LEVEL, enchantmentLevel);
            } else {
                EnchantmentHelper.updateEnchantments(stack, enchantments -> enchantments.set(holder, enchantmentLevel));
            }
        });
        return stack;
    }

    public static int getFakeEnchantmentLevel(ItemInstance tool, ResourceKey<Enchantment> enchantment) {
        if (tool.getOrDefault(BlastDataComponents.FAKE_ENCHANTMENT_ID, PLACEHOLDER_ID) == enchantment.identifier()) {
            return tool.getOrDefault(BlastDataComponents.FAKE_ENCHANTMENT_LEVEL, 0);
        }
        return 0;
    }
}
