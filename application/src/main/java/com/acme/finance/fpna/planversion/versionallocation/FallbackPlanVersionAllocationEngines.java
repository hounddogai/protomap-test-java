package com.acme.finance.fpna.planversion.versionallocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackPlanVersionAllocationEngines {
    private FallbackPlanVersionAllocationEngines() {}

    public static FallbackPlanVersionAllocationEngine defaultFallbackPlanVersionAllocationEngine(Registry flags) {
        return new FallbackPlanVersionAllocationEngine(
                new ArrayList<>(List.of(
                        new FlaggedFallbackPlanVersionAllocationAdjuster(flags, "fallback-plan-version-allocation-default", 8.1),
                        new MinimumFallbackPlanVersionAllocationAdjuster(23.4),
                        new RoundingFallbackPlanVersionAllocationAdjuster(5.0),
                        new FallbackPlanVersionAllocationInterestRateOffsetAdjuster(0.81),
                        new LabelFallbackPlanVersionAllocationAdjuster(new HashMap<>(Map.of("west", 1.24, "online", 1.22))),
                        new TieredFallbackPlanVersionAllocationAdjuster(
                                new ArrayList<>(List.of(2954.0, 5956.0, 6407.0)),
                                new ArrayList<>(List.of(1.17, 1.15, 1.0))))),
                new ArrayList<>(),
                4.7,
                32462.8);
    }
}
