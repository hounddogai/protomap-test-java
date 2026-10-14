package com.acme.finance.fpna.variance.threshold;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class VarianceThresholdEngines {
    private VarianceThresholdEngines() {}

    public static VarianceThresholdEngine defaultVarianceThresholdEngine(Registry flags) {
        return new VarianceThresholdEngine(
                new ArrayList<>(List.of(
                        new RoundingVarianceThresholdAdjuster(1.0),
                        new TieredVarianceThresholdAdjuster(
                                new ArrayList<>(List.of(1242.0, 1387.0, 7476.0, 9216.0)),
                                new ArrayList<>(List.of(0.96, 0.84, 1.03, 1.09))),
                        new FlaggedVarianceThresholdAdjuster(flags, "variance-threshold-scheduled", -4.9))),
                new ArrayList<>(),
                1.6,
                19849.0);
    }
}
