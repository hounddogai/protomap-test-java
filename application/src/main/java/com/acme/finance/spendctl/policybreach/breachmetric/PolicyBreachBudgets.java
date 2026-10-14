package com.acme.finance.spendctl.policybreach.breachmetric;

public final class PolicyBreachBudgets {
    private PolicyBreachBudgets() {}

    /** Starts a policy breach budget in status requested. */
    public static PolicyBreachBudget newPolicyBreachBudget(String code, String name) {
        return new PolicyBreachBudget(code, name, "", 0.0, 0, PolicyBreachBudgetStatus.REQUESTED);
    }
}
