package com.acme.finance.fpna.headcountplan.planbundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class FallbackHeadcountPlanBundleEngines {
    private FallbackHeadcountPlanBundleEngines() {}

    public static FallbackHeadcountPlanBundleEngine defaultFallbackHeadcountPlanBundleEngine(Registry flags) {
        return new FallbackHeadcountPlanBundleEngine(
                new ArrayList<>(List.of(
                        new MinimumFallbackHeadcountPlanBundleAdjuster(1.7),
                        new FlaggedFallbackHeadcountPlanBundleAdjuster(flags, "fallback-headcount-plan-bundle-rolling", 6.1),
                        new TieredFallbackHeadcountPlanBundleAdjuster(
                                new ArrayList<>(List.of(1458.0, 3034.0)),
                                new ArrayList<>(List.of(1.03, 1.12))),
                        new CapFallbackHeadcountPlanBundleAdjuster(31408.0),
                        new FallbackHeadcountPlanBundleBatchSizeOffsetAdjuster(0.98))),
                new ArrayList<>(),
                3.6,
                54363.4);
    }
}
