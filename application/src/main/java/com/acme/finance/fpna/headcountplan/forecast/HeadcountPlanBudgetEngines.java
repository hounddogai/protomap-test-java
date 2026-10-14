package com.acme.finance.fpna.headcountplan.forecast;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanBudgetEngines {
    private HeadcountPlanBudgetEngines() {}

    public static HeadcountPlanBudgetEngine defaultHeadcountPlanBudgetEngine(Registry flags) {
        return new HeadcountPlanBudgetEngine(
                new ArrayList<>(List.of(
                        new PercentHeadcountPlanBudgetAdjuster(10.0),
                        new CapHeadcountPlanBudgetAdjuster(11757.0),
                        new FlaggedHeadcountPlanBudgetAdjuster(flags, "headcount-plan-budget-primary", 1.4),
                        new MinimumHeadcountPlanBudgetAdjuster(39.8),
                        new HeadcountPlanBudgetTaxRateOffsetAdjuster(1.21))),
                new ArrayList<>(),
                1.8,
                33954.7);
    }
}
