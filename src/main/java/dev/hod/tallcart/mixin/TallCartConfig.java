package dev.hod.tallcart;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;
import net.fabricmc.loader.api.FabricLoader;

public final class TallCartConfig {
    private static final float DEFAULT_HEIGHT = 0.8F;
    public static final float HEIGHT = load();

    private static float load() {
        Path file = FabricLoader.getInstance().getConfigDir().resolve("tallhoppercart.properties");
        try {
            if (Files.notExists(file)) {
                Files.createDirectories(file.getParent());
                Files.writeString(file, "# Hopper minecart height in blocks (vanilla 0.7). Restart to apply.\nheight=0.8\n");
                return DEFAULT_HEIGHT;
            }
            Properties props = new Properties();
            try (var reader = Files.newBufferedReader(file)) {
                props.load(reader);
            }
            float value = Float.parseFloat(props.getProperty("height", "0.8").trim());
            if (value >= 0.1F && value <= 1.5F) {
                return value;
            }
            System.err.println("[tallhoppercart] height must be 0.1 to 1.5, using 0.8");
        } catch (IOException | IllegalArgumentException e) {
            System.err.println("[tallhoppercart] could not read config, using 0.8: " + e);
        }
        return DEFAULT_HEIGHT;
    }
}
