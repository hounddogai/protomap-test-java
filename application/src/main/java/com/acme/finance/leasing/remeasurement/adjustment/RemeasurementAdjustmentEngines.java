package com.acme.finance.leasing.remeasurement.adjustment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RemeasurementAdjustmentEngines {
    private RemeasurementAdjustmentEngines() {}

    public static RemeasurementAdjustmentEngine defaultRemeasurementAdjustmentEngine(Registry flags) {
        return new RemeasurementAdjustmentEngine(
                new ArrayList<>(List.of(
                        new FlaggedRemeasurementAdjustmentAdjuster(flags, "remeasurement-adjustment-adaptive", 7.5),
                        new LabelRemeasurementAdjustmentAdjuster(new HashMap<>(Map.of("north", 1.21))),
                        new MinimumRemeasurementAdjustmentAdjuster(43.0),
                        new TieredRemeasurementAdjustmentAdjuster(
                                new ArrayList<>(List.of(5377.0, 9322.0)),
                                new ArrayList<>(List.of(1.01, 0.81))))),
                new ArrayList<>(),
                4.5,
                49098.8);
    }
}
