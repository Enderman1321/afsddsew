package nopush.n2.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Po trafieniu perłą w blok przesuwa punkt teleportacji w głąb bloku.
 * Ustawiamy aktualną pozycję perły oraz lastRender* (pozycja sprzed kolizji).
 * Działa tam, gdzie klient jest też serwerem (singleplayer).
 */
@Mixin(EnderPearlEntity.class)
public abstract class EnderPearlEntityMixin {
    @Unique private static final Logger NOPUSH_LOG = LoggerFactory.getLogger("nopush_n_2_");

    @Inject(method = "onCollision", at = @At("HEAD"))
    private void nopush$intoBlock(HitResult hitResult, CallbackInfo ci) {
        EnderPearlEntity self = (EnderPearlEntity) (Object) this;
        EntityAccessor acc = (EntityAccessor) (Object) this;
        Entity owner = self.getOwner();
        var me = MinecraftClient.getInstance().player;
        NOPUSH_LOG.info("[nopush_n_2_] pearl hit: type={} owner={} clientPlayer={} pos={} oldPos=({}, {}, {}) vel={}",
                hitResult.getType(), owner == null ? "null" : owner.getName().getString(),
                me == null ? "null" : me.getName().getString(),
                self.getPos(), acc.nopush$getLastRenderX(), acc.nopush$getLastRenderY(), acc.nopush$getLastRenderZ(),
                self.getVelocity());

        if (hitResult.getType() != HitResult.Type.BLOCK) return;
        if (owner == null || me == null || !owner.getUuid().equals(me.getUuid())) {
            NOPUSH_LOG.info("[nopush_n_2_] skipped: owner is not the local player");
            return;
        }

        Vec3d dir = self.getVelocity();
        if (dir.lengthSquared() < 1.0E-6) {
            NOPUSH_LOG.info("[nopush_n_2_] skipped: zero velocity");
            return;
        }
        Vec3d target = hitResult.getPos().add(dir.normalize().multiply(0.6));

        self.setPosition(target);
        acc.nopush$setLastRenderX(target.x);
        acc.nopush$setLastRenderY(target.y);
        acc.nopush$setLastRenderZ(target.z);
        NOPUSH_LOG.info("[nopush_n_2_] moved teleport point into block: {}", target);
    }
}
