package art.qswqn01.lumicore;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(LumiCore.MOD_ID)
public final class LumiCore {
    public static final String MOD_ID = "lumicore";
    public static final Logger LOGGER = LogManager.getLogger();

    public LumiCore() {
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::commonSetup);
        LOGGER.info("LumiCore 0.1.0 initialized for Forge 1.16.5");
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        LOGGER.info("LumiCore common setup complete.");
    }
}
