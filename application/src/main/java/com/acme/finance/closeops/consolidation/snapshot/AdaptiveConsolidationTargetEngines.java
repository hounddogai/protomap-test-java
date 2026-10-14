package com.acme.finance.closeops.consolidation.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveConsolidationTargetEngines {
    private AdaptiveConsolidationTargetEngines() {}

    public static AdaptiveConsolidationTargetEngine defaultAdaptiveConsolidationTargetEngine() {
        return new AdaptiveConsolidationTargetEngine(
                new ArrayList<>(List.of(
                        new TieredAdaptiveConsolidationTargetAdjuster(
                                new ArrayList<>(List.of(328.0, 1519.0, 1983.0, 9570.0)),
                                new ArrayList<>(List.of(1.04, 1.17, 0.81, 1.17))),
                        new RoundingAdaptiveConsolidationTargetAdjuster(1.0),
                        new AdaptiveConsolidationTargetFloorValueOffsetAdjuster(0.84))),
                new ArrayList<>(),
                2.4,
                35806.5);
    }
}
