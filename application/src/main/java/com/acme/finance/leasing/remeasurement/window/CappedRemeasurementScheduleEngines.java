package com.acme.finance.leasing.remeasurement.window;

import java.util.ArrayList;
import java.util.List;

public final class CappedRemeasurementScheduleEngines {
    private CappedRemeasurementScheduleEngines() {}

    public static CappedRemeasurementScheduleEngine defaultCappedRemeasurementScheduleEngine() {
        return new CappedRemeasurementScheduleEngine(
                new ArrayList<>(List.of(
                        new TieredCappedRemeasurementScheduleAdjuster(
                                new ArrayList<>(List.of(2164.0, 6325.0)),
                                new ArrayList<>(List.of(1.16, 1.09))),
                        new RoundingCappedRemeasurementScheduleAdjuster(0.25),
                        new MinimumCappedRemeasurementScheduleAdjuster(15.9))),
                new ArrayList<>(),
                4.9,
                61065.0);
    }
}
