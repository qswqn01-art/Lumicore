package art.qswqn01.lumicore.client;

import art.qswqn01.lumicore.LumiCore;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = LumiCore.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class ClientCompat {
    private ClientCompat() {}

    @SubscribeEvent
    public static void onClientSetup(final FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            boolean optifine = isClassPresent("net.optifine.Config");
            boolean oculus = ModList.get().isLoaded("oculus");
            boolean iris = ModList.get().isLoaded("iris");

            LumiCore.LOGGER.info("Shader path detection: OptiFine={}, Oculus={}, Iris={}",
                    optifine, oculus, iris);

            if (optifine && oculus) {
                LumiCore.LOGGER.warn("OptiFine and Oculus are both detected. They are alternative renderers; remove one.");
            }
            if (iris) {
                LumiCore.LOGGER.warn("Iris mod id detected, but native Iris support on Forge 1.16.5 is not guaranteed.");
            }
        });
    }

    private static boolean isClassPresent(String name) {
        try {
            Class.forName(name, false, ClientCompat.class.getClassLoader());
            return true;
        } catch (ClassNotFoundException | LinkageError ignored) {
            return false;
        }
    }
}
