package com.acme.finance.investor.distribution.budget;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalDistributionBudgetRules {
    private SeasonalDistributionBudgetRules() {}

    public static SeasonalDistributionBudgetValidator defaultSeasonalDistributionBudgetValidator() {
        return new SeasonalDistributionBudgetValidator(
                new ArrayList<>(List.of(
                        new SeasonalDistributionBudgetArchivedGuardRule(3.9),
                        new SeasonalDistributionBudgetRequiredTitleRule("seasonal distribution budget needs a value"),
                        new SeasonalDistributionBudgetFloorValueRangeRule(7.2, 1185.5))));
    }
}
