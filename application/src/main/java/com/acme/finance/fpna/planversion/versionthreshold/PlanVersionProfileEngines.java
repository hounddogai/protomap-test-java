package com.acme.finance.fpna.planversion.versionthreshold;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PlanVersionProfileEngines {
    private PlanVersionProfileEngines() {}

    public static PlanVersionProfileEngine defaultPlanVersionProfileEngine(Registry flags) {
        return new PlanVersionProfileEngine(
                new ArrayList<>(List.of(
                        new MinimumPlanVersionProfileAdjuster(38.2),
                        new TieredPlanVersionProfileAdjuster(
                                new ArrayList<>(List.of(3206.0, 4037.0, 5605.0, 6001.0)),
                                new ArrayList<>(List.of(1.12, 1.02, 1.15, 1.04))),
                        new FlaggedPlanVersionProfileAdjuster(flags, "plan-version-profile-rolling", -2.8),
                        new RoundingPlanVersionProfileAdjuster(1.0))),
                new ArrayList<>(),
                1.4,
                32270.2);
    }
}
