package com.acme.finance.fpna.headcountplan.bundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class FallbackHeadcountPlanBudgetEngines {
    private FallbackHeadcountPlanBudgetEngines() {}

    public static FallbackHeadcountPlanBudgetEngine defaultFallbackHeadcountPlanBudgetEngine(Registry flags) {
        return new FallbackHeadcountPlanBudgetEngine(
                new ArrayList<>(List.of(
                        new FallbackHeadcountPlanBudgetThresholdOffsetAdjuster(1.2),
                        new FlaggedFallbackHeadcountPlanBudgetAdjuster(flags, "fallback-headcount-plan-budget-fallback", 9.4),
                        new RoundingFallbackHeadcountPlanBudgetAdjuster(5.0))),
                new ArrayList<>(),
                0.2,
                48472.2);
    }
}
