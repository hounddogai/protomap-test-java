package com.acme.finance.closeops.periodclose.closeallocation;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalPeriodCloseAllocationRules {
    private SeasonalPeriodCloseAllocationRules() {}

    public static SeasonalPeriodCloseAllocationValidator defaultSeasonalPeriodCloseAllocationValidator() {
        return new SeasonalPeriodCloseAllocationValidator(
                new ArrayList<>(List.of(
                        new SeasonalPeriodCloseAllocationRequiredUnitRule("seasonal period close allocation needs a value"),
                        new SeasonalPeriodCloseAllocationExpiresAtRangeRule(32, 120),
                        new SeasonalPeriodCloseAllocationTitleLengthRule(80),
                        new SeasonalPeriodCloseAllocationCategoryLengthRule(16),
                        new SeasonalPeriodCloseAllocationRequiredTitleRule("seasonal period close allocation needs an entry"),
                        new SeasonalPeriodCloseAllocationUnitLengthRule(1000))));
    }
}
