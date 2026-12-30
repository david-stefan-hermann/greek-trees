package greektrees;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;

/** Client side: a thrown olive pit is drawn as its item, like a snowball. */
public final class GreekTreesClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, GreekTrees.OLIVE_PIT_ENTITY,
                ThrownItemRenderer::new);
    }
}
