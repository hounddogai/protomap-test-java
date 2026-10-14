package com.acme.finance.investor.distribution.mapping;

public final class DistributionBudgets {
    private DistributionBudgets() {}

    /** Starts a distribution budget in status proposed. */
    public static DistributionBudget newDistributionBudget(String code, String name) {
        return new DistributionBudget(
                code,
                name,
                0,
                0.0,
                "",
                0.0,
                false,
                "",
                false,
                "",
                "",
                DistributionBudgetStatus.PROPOSED);
    }
}
