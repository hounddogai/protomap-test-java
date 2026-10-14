package com.acme.finance.spendctl.policybreach.plan;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class SeasonalPolicyBreachBudgetEngines {
    private SeasonalPolicyBreachBudgetEngines() {}

    public static SeasonalPolicyBreachBudgetEngine defaultSeasonalPolicyBreachBudgetEngine(Registry flags) {
        return new SeasonalPolicyBreachBudgetEngine(
                new ArrayList<>(List.of(
                        new RoundingSeasonalPolicyBreachBudgetAdjuster(0.1),
                        new FlaggedSeasonalPolicyBreachBudgetAdjuster(flags, "seasonal-policy-breach-budget-primary", 5.4),
                        new SeasonalPolicyBreachBudgetCreatedAtOffsetAdjuster(0.05),
                        new CapSeasonalPolicyBreachBudgetAdjuster(31139.0),
                        new PercentSeasonalPolicyBreachBudgetAdjuster(21.9),
                        new MinimumSeasonalPolicyBreachBudgetAdjuster(18.8))),
                new ArrayList<>(),
                4.4,
                84329.8);
    }
}
