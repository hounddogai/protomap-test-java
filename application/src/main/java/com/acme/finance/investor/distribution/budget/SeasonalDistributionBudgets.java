package com.acme.finance.investor.distribution.budget;

public final class SeasonalDistributionBudgets {
    private SeasonalDistributionBudgets() {}

    /** Starts a seasonal distribution budget in status proposed. */
    public static SeasonalDistributionBudget newSeasonalDistributionBudget(String code, String title) {
        return new SeasonalDistributionBudget(
                code,
                title,
                false,
                0.0,
                0.0,
                "",
                0,
                "",
                SeasonalDistributionBudgetStatus.PROPOSED);
    }
}
