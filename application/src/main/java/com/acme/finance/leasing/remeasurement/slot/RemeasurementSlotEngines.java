package com.acme.finance.leasing.remeasurement.slot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RemeasurementSlotEngines {
    private RemeasurementSlotEngines() {}

    public static RemeasurementSlotEngine defaultRemeasurementSlotEngine(Registry flags) {
        return new RemeasurementSlotEngine(
                new ArrayList<>(List.of(
                        new TieredRemeasurementSlotAdjuster(
                                new ArrayList<>(List.of(8454.0, 9296.0)),
                                new ArrayList<>(List.of(0.88, 1.13))),
                        new MinimumRemeasurementSlotAdjuster(32.4),
                        new FlaggedRemeasurementSlotAdjuster(flags, "remeasurement-slot-capped", 1.4),
                        new CapRemeasurementSlotAdjuster(11897.0),
                        new PercentRemeasurementSlotAdjuster(10.0),
                        new RemeasurementSlotExposureOffsetAdjuster(0.57))),
                new ArrayList<>(),
                4.2,
                8052.7);
    }
}
