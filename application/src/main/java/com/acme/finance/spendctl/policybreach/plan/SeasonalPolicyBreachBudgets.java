package com.acme.finance.spendctl.policybreach.plan;

public final class SeasonalPolicyBreachBudgets {
    private SeasonalPolicyBreachBudgets() {}

    /** Starts a seasonal policy breach budget in status proposed. */
    public static SeasonalPolicyBreachBudget newSeasonalPolicyBreachBudget(String code, String label) {
        return new SeasonalPolicyBreachBudget(
                code,
                label,
                0,
                0,
                0.0,
                false,
                "",
                "",
                SeasonalPolicyBreachBudgetStatus.PROPOSED);
    }
}
