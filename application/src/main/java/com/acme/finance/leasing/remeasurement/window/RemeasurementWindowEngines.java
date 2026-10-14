package com.acme.finance.leasing.remeasurement.window;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RemeasurementWindowEngines {
    private RemeasurementWindowEngines() {}

    public static RemeasurementWindowEngine defaultRemeasurementWindowEngine(Registry flags) {
        return new RemeasurementWindowEngine(
                new ArrayList<>(List.of(
                        new RoundingRemeasurementWindowAdjuster(5.0),
                        new CapRemeasurementWindowAdjuster(36705.0),
                        new PercentRemeasurementWindowAdjuster(13.6),
                        new RemeasurementWindowQuantityOffsetAdjuster(0.28),
                        new FlaggedRemeasurementWindowAdjuster(flags, "remeasurement-window-seasonal", -2.9),
                        new TieredRemeasurementWindowAdjuster(
                                new ArrayList<>(List.of(1293.0, 2258.0)),
                                new ArrayList<>(List.of(0.84, 0.92))))),
                new ArrayList<>(),
                2.9,
                40555.6);
    }
}
