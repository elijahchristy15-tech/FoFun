package net.eli.fofun.block.custom;



import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

import java.util.Properties;

public class error extends Block {
    public error(Properties properties) {
        super(properties);
    }


    @Override
    public void stepOn(Level pLevel, BlockPos pPos, BlockState pState, Entity pEntity) {
        if (!pLevel.isClientSide && pEntity instanceof ItemEntity itemEntity) {
            if (itemEntity.getItem().getItem() == Items.OAK_PLANKS) {
                ItemStack stack = itemEntity.getItem();
                if (stack.is(Items.OAK_PLANKS)) {
                    itemEntity.setItem(new ItemStack(Items.COMMAND_BLOCK, stack.getCount()));
                }
            }
        }
        super.stepOn(pLevel, pPos, pState, pEntity);
    }
}
