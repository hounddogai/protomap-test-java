package com.acme.finance.credit.limitbreach.breachbundle;

public final class LimitBreachBudgets {
    private LimitBreachBudgets() {}

    /** Starts a limit breach budget in status planned. */
    public static LimitBreachBudget newLimitBreachBudget(String code, String label) {
        return new LimitBreachBudget(code, label, "", 0, false, 0.0, 0, 0.0, 0, 0, LimitBreachBudgetStatus.PLANNED);
    }
}
