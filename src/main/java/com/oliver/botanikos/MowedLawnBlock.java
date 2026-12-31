package com.oliver.botanikos;

import com.oliver.botanikos.options.OptionPolicy;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.HorizontalFacingBlock;
import net.minecraft.client.item.TooltipContext;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.item.ItemStack;
import net.minecraft.state.StateManager;
import net.minecraft.text.Text;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;

public class MowedLawnBlock extends HorizontalFacingBlock {
    // Every slope contains this base and central plateau. The upper face still culls under solid cover.
    private static final VoxelShape FULL_LAWN_OCCLUSION = VoxelShapes.union(
        createCuboidShape(0, 0, 0, 16, 14, 16), createCuboidShape(5, 14, 5, 11, 16, 11));

    public MowedLawnBlock(Settings settings) {
        super(settings);
        setDefaultState(getStateManager().getDefaultState().with(FACING, Direction.NORTH));
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    @Override
    public BlockState getPlacementState(ItemPlacementContext context) {
        return getDefaultState().with(FACING, context.getHorizontalPlayerFacing());
    }

    @Override
    public ActionResult onUse(BlockState state, net.minecraft.world.World world, BlockPos pos, PlayerEntity player,
                              Hand hand, BlockHitResult hit) {
        if (hand != Hand.MAIN_HAND || player.isSpectator()
                || !OptionPolicy.primary(state, player.getStackInHand(hand), player.getOffHandStack(), player.shouldCancelInteraction())) {
            return ActionResult.PASS;
        }
        if (!world.isClient && player.canModifyAt(world, pos)) {
            var facing = state.get(FACING);
            world.setBlockState(pos, state.with(FACING, player.shouldCancelInteraction()
                ? facing.rotateYCounterclockwise() : facing.rotateYClockwise()), Block.NOTIFY_ALL);
        }
        return ActionResult.success(world.isClient);
    }

    @Override
    public void appendTooltip(ItemStack stack, BlockView world, List<Text> tooltip, TooltipContext context) {
        tooltip.add(Text.translatable("tooltip.botanikos.lawn.direction").formatted(Formatting.GRAY));
        if (this instanceof MowedLawnLayerBlock) {
            tooltip.add(Text.translatable("tooltip.botanikos.lawn.layers").formatted(Formatting.GRAY));
        }
    }

    @Override
    public VoxelShape getCullingShape(BlockState state, BlockView world, BlockPos pos) {
        return FULL_LAWN_OCCLUSION;
    }

    @Override
    public int getOpacity(BlockState state, BlockView world, BlockPos pos) {
        // A bevel exposes a neighbour's rim, but light still cannot pass through the soil.
        return state.isOpaque() ? world.getMaxLightLevel() : super.getOpacity(state, world, pos);
    }

    @Override
    public BlockState rotate(BlockState state, BlockRotation rotation) {
        return state.with(FACING, rotation.rotate(state.get(FACING)));
    }

    @Override
    public BlockState mirror(BlockState state, BlockMirror mirror) {
        return state.rotate(mirror.getRotation(state.get(FACING)));
    }
}
