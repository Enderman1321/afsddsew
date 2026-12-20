package nopush.n2;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.text.Text;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NoPushClient implements ClientModInitializer {
    private static final Logger LOG = LoggerFactory.getLogger("nopush_n_2_");

    @Override
    public void onInitializeClient() {
        LOG.info("[nopush_n_2_] mod załadowany (v3)");
        ClientPlayConnectionEvents.JOIN.register((handler, sender, client) ->
                client.execute(() -> {
                    if (client.player != null) {
                        client.player.sendMessage(Text.literal("[no-push n_2_ v3] mod załadowany"), false);
                    }
                }));
    }
}
