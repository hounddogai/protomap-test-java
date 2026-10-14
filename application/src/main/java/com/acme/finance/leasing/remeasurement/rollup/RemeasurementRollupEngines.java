package com.acme.finance.leasing.remeasurement.rollup;

import java.util.ArrayList;
import java.util.List;

public final class RemeasurementRollupEngines {
    private RemeasurementRollupEngines() {}

    public static RemeasurementRollupEngine defaultRemeasurementRollupEngine() {
        return new RemeasurementRollupEngine(
                new ArrayList<>(List.of(
                        new TieredRemeasurementRollupAdjuster(
                                new ArrayList<>(List.of(5386.0, 9390.0)),
                                new ArrayList<>(List.of(1.08, 1.16))),
                        new MinimumRemeasurementRollupAdjuster(15.5),
                        new RoundingRemeasurementRollupAdjuster(5.0),
                        new RemeasurementRollupCeilingOffsetAdjuster(0.3),
                        new CapRemeasurementRollupAdjuster(17998.0))),
                new ArrayList<>(),
                3.4,
                48007.9);
    }
}
