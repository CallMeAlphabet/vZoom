package com.vzoom.range;

import java.lang.reflect.Method;

public final class NeoForgeVersion {
    private NeoForgeVersion() {
    }

    public static String minecraft() {
        try {
            Class<?> loader = Class.forName("net.neoforged.fml.loading.FMLLoader");
            Object versionInfo;
            try {
                versionInfo = loader.getMethod("versionInfo").invoke(null);
            } catch (NoSuchMethodException e) {
                Object current = loader.getMethod("getCurrent").invoke(null);
                versionInfo = current.getClass().getMethod("getVersionInfo").invoke(current);
            }
            Method mcVersion = versionInfo.getClass().getMethod("mcVersion");
            return (String) mcVersion.invoke(versionInfo);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Unable to read the Minecraft version", e);
        }
    }
}
