package com.diamondcompass;

import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.item.TooltipContext;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.TooltipContext.Type;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.List;

public class DiamondCompassItem extends Item {
    private static final int SEARCH_RADIUS = 50;

    public DiamondCompassItem(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);

        if (world.isClient) {
            return TypedActionResult.success(stack);
        }

        BlockPos origin = user.getBlockPos();
        BlockPos nearest = findNearestDiamondOre(world, origin);

        if (nearest != null) {
            double distance = Math.sqrt(origin.getSquaredDistance(nearest));
            user.sendMessage(Text.translatable(
                    "message.diamondcompass.found",
                    nearest.getX(), nearest.getY(), nearest.getZ(),
                    String.format("%.1f", distance)
            ).formatted(Formatting.AQUA), false);

            world.playSound(null, origin, SoundEvents.BLOCK_NOTE_BLOCK_CHIME.value(),
                    SoundCategory.PLAYERS, 1.0f, 1.5f);
        } else {
            user.sendMessage(Text.translatable("message.diamondcompass.not_found")
                    .formatted(Formatting.GRAY), false);

            world.playSound(null, origin, SoundEvents.BLOCK_NOTE_BLOCK_BASS.value(),
                    SoundCategory.PLAYERS, 1.0f, 0.6f);
        }

        user.getItemCooldownManager().set(this, 20);
        return TypedActionResult.success(stack);
    }

    private BlockPos findNearestDiamondOre(World world, BlockPos origin) {
        BlockPos.Mutable checkPos = new BlockPos.Mutable();
        BlockPos best = null;
        double bestDistSq = Double.MAX_VALUE;

        int minY = world.getBottomY();
        int maxY = world.getTopY();

        for (int dx = -SEARCH_RADIUS; dx <= SEARCH_RADIUS; dx++) {
            for (int dy = -SEARCH_RADIUS; dy <= SEARCH_RADIUS; dy++) {
                for (int dz = -SEARCH_RADIUS; dz <= SEARCH_RADIUS; dz++) {
                    int x = origin.getX() + dx;
                    int y = origin.getY() + dy;
                    int z = origin.getZ() + dz;

                    if (y < minY || y >= maxY) {
                        continue;
                    }

                    double distSq = dx * dx + dy * dy + dz * dz;
                    if (distSq > (double) SEARCH_RADIUS * SEARCH_RADIUS || distSq >= bestDistSq) {
                        continue;
                    }

                    checkPos.set(x, y, z);
                    Block block = world.getBlockState(checkPos).getBlock();
                    if (block == Blocks.DIAMOND_ORE || block == Blocks.DEEPSLATE_DIAMOND_ORE) {
                        best = checkPos.toImmutable();
                        bestDistSq = distSq;
                    }
                }
            }
        }

        return best;
    }

    @Override
    public void appendTooltip(ItemStack stack, World world, List<Text> tooltip, TooltipContext context) {
        tooltip.add(Text.translatable("item.diamondcompass.diamond_compass.tooltip")
                .formatted(Formatting.DARK_GRAY));
        super.appendTooltip(stack, world, tooltip, context);
    }
}