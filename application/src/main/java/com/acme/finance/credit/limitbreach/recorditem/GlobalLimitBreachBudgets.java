package com.acme.finance.credit.limitbreach.recorditem;

import java.util.HashMap;

public final class GlobalLimitBreachBudgets {
    private GlobalLimitBreachBudgets() {}

    /** Starts a global limit breach budget in status draft. */
    public static GlobalLimitBreachBudget newGlobalLimitBreachBudget(String code, String name) {
        return new GlobalLimitBreachBudget(
                code,
                name,
                0.0,
                0.0,
                "",
                "",
                "",
                0,
                new HashMap<>(),
                0.0,
                "",
                GlobalLimitBreachBudgetStatus.DRAFT);
    }
}
