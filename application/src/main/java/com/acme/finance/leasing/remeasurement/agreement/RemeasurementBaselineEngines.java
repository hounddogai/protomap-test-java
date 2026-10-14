package com.acme.finance.leasing.remeasurement.agreement;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RemeasurementBaselineEngines {
    private RemeasurementBaselineEngines() {}

    public static RemeasurementBaselineEngine defaultRemeasurementBaselineEngine(Registry flags) {
        return new RemeasurementBaselineEngine(
                new ArrayList<>(List.of(
                        new PercentRemeasurementBaselineAdjuster(7.4),
                        new TieredRemeasurementBaselineAdjuster(
                                new ArrayList<>(List.of(2861.0, 5602.0, 9719.0, 9724.0)),
                                new ArrayList<>(List.of(1.15, 1.08, 0.82, 0.97))),
                        new FlaggedRemeasurementBaselineAdjuster(flags, "remeasurement-baseline-default", 5.7),
                        new CapRemeasurementBaselineAdjuster(39028.0),
                        new RemeasurementBaselineInterestRateOffsetAdjuster(0.8))),
                new ArrayList<>(),
                0.2,
                87891.8);
    }
}
