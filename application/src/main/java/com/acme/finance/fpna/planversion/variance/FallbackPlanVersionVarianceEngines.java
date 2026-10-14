package com.acme.finance.fpna.planversion.variance;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackPlanVersionVarianceEngines {
    private FallbackPlanVersionVarianceEngines() {}

    public static FallbackPlanVersionVarianceEngine defaultFallbackPlanVersionVarianceEngine(Registry flags) {
        return new FallbackPlanVersionVarianceEngine(
                new ArrayList<>(List.of(
                        new PercentFallbackPlanVersionVarianceAdjuster(10.3),
                        new RoundingFallbackPlanVersionVarianceAdjuster(0.5),
                        new FlaggedFallbackPlanVersionVarianceAdjuster(flags, "fallback-plan-version-variance-capped", 4.8),
                        new MinimumFallbackPlanVersionVarianceAdjuster(11.1),
                        new TitleFallbackPlanVersionVarianceAdjuster(
                                new HashMap<>(Map.of("retail", 1.22, "north", 0.7, "central", 1.05))))),
                new ArrayList<>(),
                3.0,
                2857.4);
    }
}
