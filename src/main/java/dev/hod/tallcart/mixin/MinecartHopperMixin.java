package dev.hod.tallcart.mixin;

import dev.hod.tallcart.TallCartConfig;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.vehicle.minecart.MinecartHopper;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecartHopper.class)
public abstract class MinecartHopperMixin extends Entity {

    private MinecartHopperMixin(EntityType<?> type, Level level) {
        super(type, level);
    }

    @Override
    public EntityDimensions getDimensions(Pose pose) {
        return getType().getDimensions().scale(1.0F, TallCartConfig.HEIGHT / 0.7F);
    }

    @Inject(method = "<init>", at = @At("TAIL"))
    private void tallcart$applyHeight(CallbackInfo ci) {
        refreshDimensions();
    }
}