package com.acme.finance.investor.distribution.profile;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveDistributionCheckpointEngines {
    private AdaptiveDistributionCheckpointEngines() {}

    public static AdaptiveDistributionCheckpointEngine defaultAdaptiveDistributionCheckpointEngine() {
        return new AdaptiveDistributionCheckpointEngine(
                new ArrayList<>(List.of(
                        new CapAdaptiveDistributionCheckpointAdjuster(11265.0),
                        new AdaptiveDistributionCheckpointFxRateOffsetAdjuster(0.27),
                        new TieredAdaptiveDistributionCheckpointAdjuster(
                                new ArrayList<>(List.of(242.0, 4303.0, 5752.0, 8495.0)),
                                new ArrayList<>(List.of(0.94, 1.08, 1.02, 0.95))))),
                new ArrayList<>(),
                1.0,
                41220.7);
    }
}
