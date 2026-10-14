package com.acme.finance.credit.covenant.recorditem;

import java.util.HashMap;

public final class CovenantBudgets {
    private CovenantBudgets() {}

    /** Starts a covenant budget in status idle. */
    public static CovenantBudget newCovenantBudget(String code, String title) {
        return new CovenantBudget(code, title, new HashMap<>(), "", 0, 0, 0.0, 0.0, 0, 0.0, CovenantBudgetStatus.IDLE);
    }
}
