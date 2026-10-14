package com.acme.finance.leasing.remeasurement.rollup;

import java.util.ArrayList;
import java.util.List;

public final class RemeasurementPreferenceEngines {
    private RemeasurementPreferenceEngines() {}

    public static RemeasurementPreferenceEngine defaultRemeasurementPreferenceEngine() {
        return new RemeasurementPreferenceEngine(
                new ArrayList<>(List.of(
                        new RoundingRemeasurementPreferenceAdjuster(0.05),
                        new PercentRemeasurementPreferenceAdjuster(-13.5),
                        new TieredRemeasurementPreferenceAdjuster(
                                new ArrayList<>(List.of(1809.0, 1850.0, 2278.0, 4802.0)),
                                new ArrayList<>(List.of(1.02, 1.0, 1.09, 1.0))))),
                new ArrayList<>(),
                2.4,
                14949.1);
    }
}
