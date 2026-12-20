package nopush.n2.mixin;

import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Dostęp do pól lastRender* z klasy Entity (nie da się ich @Shadow-ować z podklasy). */
@Mixin(Entity.class)
public interface EntityAccessor {
    @Accessor("lastRenderX") double nopush$getLastRenderX();
    @Accessor("lastRenderY") double nopush$getLastRenderY();
    @Accessor("lastRenderZ") double nopush$getLastRenderZ();
    @Accessor("lastRenderX") void nopush$setLastRenderX(double v);
    @Accessor("lastRenderY") void nopush$setLastRenderY(double v);
    @Accessor("lastRenderZ") void nopush$setLastRenderZ(double v);
}
