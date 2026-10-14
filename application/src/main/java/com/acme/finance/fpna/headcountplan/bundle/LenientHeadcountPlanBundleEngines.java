package com.acme.finance.fpna.headcountplan.bundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientHeadcountPlanBundleEngines {
    private LenientHeadcountPlanBundleEngines() {}

    public static LenientHeadcountPlanBundleEngine defaultLenientHeadcountPlanBundleEngine(Registry flags) {
        return new LenientHeadcountPlanBundleEngine(
                new ArrayList<>(List.of(
                        new SegmentLenientHeadcountPlanBundleAdjuster(new HashMap<>(Map.of("south", 1.16))),
                        new LenientHeadcountPlanBundlePriorityOffsetAdjuster(1.91),
                        new MinimumLenientHeadcountPlanBundleAdjuster(48.2),
                        new TieredLenientHeadcountPlanBundleAdjuster(
                                new ArrayList<>(List.of(4846.0, 4978.0)),
                                new ArrayList<>(List.of(0.95, 1.19))),
                        new FlaggedLenientHeadcountPlanBundleAdjuster(flags, "lenient-headcount-plan-bundle-legacy", 8.4),
                        new CapLenientHeadcountPlanBundleAdjuster(27513.0))),
                new ArrayList<>(),
                3.2,
                98192.7);
    }
}
