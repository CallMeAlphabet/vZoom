package com.vzoom.range;

import net.minecraft.client.gui.screens.Screen;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModLoadingContext;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.common.NeoForge;

@Mod("vzoom")
public final class NeoForgeRangeBootstrap {
    public NeoForgeRangeBootstrap(IEventBus modBus) {
        String version = NeoForgeVersion.minecraft();
        String adapter = RangeSupport.adapter(version);
        try {
            modBus.register(Class.forName(adapter + ".VZoomClient$ModBus"));
            NeoForge.EVENT_BUS.register(Class.forName(adapter + ".VZoomClient$GameBus"));
            Class.forName(adapter + ".config.VZoomConfigIo").getMethod("load").invoke(null);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Unable to initialize vZoom for Minecraft " + version, e);
        }
        ModLoadingContext.get().getActiveContainer().registerExtensionPoint(
                IConfigScreenFactory.class,
                (minecraft, parent) -> configScreen(adapter, parent));
    }

    private static Screen configScreen(String adapter, Screen parent) {
        try {
            return (Screen) Class.forName(adapter + ".gui.VZoomConfigScreen").getConstructor(Screen.class).newInstance(parent);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Unable to open the vZoom config screen", e);
        }
    }
}
