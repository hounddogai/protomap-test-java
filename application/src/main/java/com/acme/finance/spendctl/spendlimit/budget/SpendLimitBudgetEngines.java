package com.acme.finance.spendctl.spendlimit.budget;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class SpendLimitBudgetEngines {
    private SpendLimitBudgetEngines() {}

    public static SpendLimitBudgetEngine defaultSpendLimitBudgetEngine(Registry flags) {
        return new SpendLimitBudgetEngine(
                new ArrayList<>(List.of(
                        new CapSpendLimitBudgetAdjuster(7936.0),
                        new RoundingSpendLimitBudgetAdjuster(0.5),
                        new PercentSpendLimitBudgetAdjuster(7.1),
                        new FlaggedSpendLimitBudgetAdjuster(flags, "spend-limit-budget-adaptive", -2.8))),
                new ArrayList<>(),
                0.9,
                90882.1);
    }
}
