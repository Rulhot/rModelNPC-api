package ru.rulhot.rModelNPC.api;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.function.Consumer;
import java.util.List;
import java.util.Set;
import java.util.UUID;

public interface ModelNpcApi {

    @NotNull List<String> models();

    @NotNull List<String> animations(@NotNull String model);

    @Nullable TemporaryNpc spawnInteractive(@NotNull String model, @NotNull Location location,
                                            @NotNull Options options, @NotNull Consumer<Interaction> onInteract);

    @Nullable TemporaryNpc spawnFor(@NotNull Player viewer, @NotNull String model, @NotNull Location location,
                                    @NotNull Options options, @NotNull Consumer<Interaction> onInteract);

    enum Button { LEFT, RIGHT }

    record Interaction(@NotNull Player player, @NotNull String npcId, @NotNull Button button,
                       @Nullable Integer zoneId, @Nullable String zoneName) {}

    boolean hasModel(@NotNull String model);

    @Nullable TemporaryNpc spawn(@NotNull String model, @NotNull Location location, @NotNull Options options,
                                 @NotNull Consumer<Player> onClick);

    record Options(double scale, boolean look, double lookDistance, @Nullable String animation, boolean collidable) {
        public static final Options DEFAULT = new Options(1, false, -1, null, false);
    }

    interface TemporaryNpc {

        @NotNull Location location();

        @NotNull String id();
        @NotNull String model();
        boolean isActive();
        @NotNull Set<UUID> viewers();
        boolean teleport(@NotNull Location destination);
        boolean setScale(double scale);
        boolean setLook(boolean enabled, double radius);
        boolean playAnimation(@NotNull String name, boolean loop);
        boolean stopAnimation();
        void remove();
    }
}
