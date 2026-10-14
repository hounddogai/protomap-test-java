package com.acme.finance.fpna.variance.threshold;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryVarianceThresholdEngines {
    private PrimaryVarianceThresholdEngines() {}

    public static PrimaryVarianceThresholdEngine defaultPrimaryVarianceThresholdEngine() {
        return new PrimaryVarianceThresholdEngine(
                new ArrayList<>(List.of(
                        new CapPrimaryVarianceThresholdAdjuster(24655.0),
                        new RoundingPrimaryVarianceThresholdAdjuster(1.0),
                        new MinimumPrimaryVarianceThresholdAdjuster(3.1),
                        new TieredPrimaryVarianceThresholdAdjuster(
                                new ArrayList<>(List.of(48.0, 2719.0, 6552.0, 6652.0)),
                                new ArrayList<>(List.of(1.04, 1.13, 0.83, 1.15))),
                        new PercentPrimaryVarianceThresholdAdjuster(-9.2),
                        new PrimaryVarianceThresholdInterestRateOffsetAdjuster(0.16))),
                new ArrayList<>(),
                4.2,
                30490.9);
    }
}
