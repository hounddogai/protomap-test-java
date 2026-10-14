package com.acme.finance.fpna.variance.recorditem;

import java.util.ArrayList;

public final class VarianceBudgets {
    private VarianceBudgets() {}

    /** Starts a variance budget in status open. */
    public static VarianceBudget newVarianceBudget(String code, String name) {
        return new VarianceBudget(code, name, new ArrayList<>(), "", 0.0, "", 0.0, 0, 0.0, VarianceBudgetStatus.OPEN);
    }
}
