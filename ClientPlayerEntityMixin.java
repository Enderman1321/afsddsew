package nopush.n2.mixin;

import net.minecraft.client.network.ClientPlayerEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Blokuje wypychanie gracza z bloków (np. po teleportacji perłą w ciasne miejsce).
 */
@Mixin(ClientPlayerEntity.class)
public abstract class ClientPlayerEntityMixin {
    @Unique private static final Logger NOPUSH_LOG = LoggerFactory.getLogger("nopush_n_2_");
    @Unique private static int nopush$logged = 0;

    @Inject(method = "pushOutOfBlocks", at = @At("HEAD"), cancellable = true)
    private void nopush$cancelBlockPush(double x, double z, CallbackInfo ci) {
        if (nopush$logged < 5) {
            nopush$logged++;
            NOPUSH_LOG.info("[nopush_n_2_] blocked pushOutOfBlocks ({}/5 logged)", nopush$logged);
        }
        ci.cancel();
    }
}
