package com.acme.finance.fpna.planversion.tier;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PlanVersionDigestEngines {
    private PlanVersionDigestEngines() {}

    public static PlanVersionDigestEngine defaultPlanVersionDigestEngine(Registry flags) {
        return new PlanVersionDigestEngine(
                new ArrayList<>(List.of(
                        new FlaggedPlanVersionDigestAdjuster(flags, "plan-version-digest-strict", -4.1),
                        new PlanVersionDigestBudgetOffsetAdjuster(1.88),
                        new RoundingPlanVersionDigestAdjuster(1.0),
                        new TieredPlanVersionDigestAdjuster(
                                new ArrayList<>(List.of(7948.0, 9165.0, 9353.0)),
                                new ArrayList<>(List.of(1.16, 0.88, 0.99))),
                        new PercentPlanVersionDigestAdjuster(2.6))),
                new ArrayList<>(),
                3.3,
                68267.0);
    }
}
