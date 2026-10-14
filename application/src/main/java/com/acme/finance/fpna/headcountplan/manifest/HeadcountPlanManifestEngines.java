package com.acme.finance.fpna.headcountplan.manifest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class HeadcountPlanManifestEngines {
    private HeadcountPlanManifestEngines() {}

    public static HeadcountPlanManifestEngine defaultHeadcountPlanManifestEngine(Registry flags) {
        return new HeadcountPlanManifestEngine(
                new ArrayList<>(List.of(
                        new MinimumHeadcountPlanManifestAdjuster(7.8),
                        new RoundingHeadcountPlanManifestAdjuster(0.1),
                        new FlaggedHeadcountPlanManifestAdjuster(flags, "headcount-plan-manifest-rolling", 5.4),
                        new UnitHeadcountPlanManifestAdjuster(new HashMap<>(Map.of("online", 1.08, "retail", 1.18))))),
                new ArrayList<>(),
                1.0,
                32917.7);
    }
}
