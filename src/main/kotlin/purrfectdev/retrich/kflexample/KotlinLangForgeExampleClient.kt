package purrfectdev.retrich.kflexample

import net.minecraft.client.Minecraft
import net.neoforged.api.distmarker.Dist
import net.neoforged.bus.api.SubscribeEvent
import net.neoforged.fml.ModContainer
import net.neoforged.fml.common.EventBusSubscriber
import net.neoforged.fml.common.Mod
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent
import net.neoforged.neoforge.client.gui.ConfigurationScreen
import net.neoforged.neoforge.client.gui.IConfigScreenFactory

@Mod(value = KotlinLangForgeExample.MODID, dist = [Dist.CLIENT])
@EventBusSubscriber(modid = KotlinLangForgeExample.MODID, value = [Dist.CLIENT])
class KotlinLangForgeExampleClient(container: ModContainer) {
    init {
        container.registerExtensionPoint(
            IConfigScreenFactory::class.java,
            IConfigScreenFactory(::ConfigurationScreen),
        )
    }

    companion object {
        @SubscribeEvent
        @JvmStatic
        fun onClientSetup(event: FMLClientSetupEvent) {
            KotlinLangForgeExample.LOGGER.info("HELLO FROM CLIENT SETUP")
            KotlinLangForgeExample.LOGGER.info(
                "MINECRAFT NAME >> {}",
                Minecraft.getInstance().user.name,
            )
        }
    }
}
