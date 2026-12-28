package net.darktree.led.block;

import net.darktree.led.util.LedType;
import net.darktree.led.util.TooltippedBlock;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.RedstoneLampBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.function.Consumer;

public class DiodeLampBlock extends RedstoneLampBlock implements TooltippedBlock {

    public final LedType type;

    public DiodeLampBlock(BlockBehaviour.Properties settings, LedType type) {
        super(type.variant.applySettings(settings).lightLevel(state -> state.getValue(LIT) ? type.variant.getLightLevel() : 0));
        this.type = type;
    }

    public BlockState applyState(BlockState from, BlockState to) {
        return to.setValue(LIT, from.getValue(LIT));
    }

    @Override
    public void appendTooltip(ItemStack stack, Item.TooltipContext context, Consumer<Component> consumer, TooltipFlag options) {
        final String text = type.variant.getTooltip();

        if (text != null) {
            consumer.accept(Component.translatable(text).withStyle(ChatFormatting.GRAY));
        }
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return Shapes.block();
    }

}
