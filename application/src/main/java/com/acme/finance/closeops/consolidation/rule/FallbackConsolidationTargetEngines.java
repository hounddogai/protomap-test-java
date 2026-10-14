package com.acme.finance.closeops.consolidation.rule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class FallbackConsolidationTargetEngines {
    private FallbackConsolidationTargetEngines() {}

    public static FallbackConsolidationTargetEngine defaultFallbackConsolidationTargetEngine(Registry flags) {
        return new FallbackConsolidationTargetEngine(
                new ArrayList<>(List.of(
                        new RoundingFallbackConsolidationTargetAdjuster(1.0),
                        new FlaggedFallbackConsolidationTargetAdjuster(flags, "fallback-consolidation-target-tiered", 0.3),
                        new TieredFallbackConsolidationTargetAdjuster(
                                new ArrayList<>(List.of(1334.0, 1648.0, 5740.0, 8739.0)),
                                new ArrayList<>(List.of(1.05, 1.14, 0.81, 1.06))),
                        new PercentFallbackConsolidationTargetAdjuster(17.2),
                        new FallbackConsolidationTargetDurationMinutesOffsetAdjuster(1.36))),
                new ArrayList<>(),
                2.6,
                31933.9);
    }
}
