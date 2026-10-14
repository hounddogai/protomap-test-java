package com.acme.finance.fpna.driver.metric;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AdaptiveDriverBaselineEngines {
    private AdaptiveDriverBaselineEngines() {}

    public static AdaptiveDriverBaselineEngine defaultAdaptiveDriverBaselineEngine(Registry flags) {
        return new AdaptiveDriverBaselineEngine(
                new ArrayList<>(List.of(
                        new AdaptiveDriverBaselineCapacityOffsetAdjuster(0.99),
                        new MinimumAdaptiveDriverBaselineAdjuster(27.1),
                        new TieredAdaptiveDriverBaselineAdjuster(
                                new ArrayList<>(List.of(446.0, 3163.0, 5722.0, 7658.0)),
                                new ArrayList<>(List.of(0.83, 0.81, 1.16, 0.97))),
                        new FlaggedAdaptiveDriverBaselineAdjuster(flags, "adaptive-driver-baseline-primary", -2.1),
                        new PercentAdaptiveDriverBaselineAdjuster(18.0))),
                new ArrayList<>(),
                1.4,
                65320.1);
    }
}
