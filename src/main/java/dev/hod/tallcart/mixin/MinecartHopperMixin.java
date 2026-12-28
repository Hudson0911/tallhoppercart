package dev.hod.tallcart.mixin;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.vehicle.minecart.MinecartHopper;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecartHopper.class)
public abstract class MinecartHopperMixin extends Entity {
    /** Vanilla is 0.7. Change this to tune how easily the cart catches. */
    @Unique
    private static final float TALLCART_HEIGHT = 0.9F;

    private MinecartHopperMixin(EntityType<?> type, Level level) {
        super(type, level);
    }

    @Override
    public EntityDimensions getDimensions(Pose pose) {
        return getType().getDimensions().scale(1.0F, TALLCART_HEIGHT / 0.7F);
    }

    @Inject(method = "<init>", at = @At("TAIL"))
    private void tallcart$applyHeight(CallbackInfo ci) {
        refreshDimensions();
    }
}
