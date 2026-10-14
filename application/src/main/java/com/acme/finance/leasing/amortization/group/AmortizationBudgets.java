package com.acme.finance.leasing.amortization.group;

import java.util.HashMap;

public final class AmortizationBudgets {
    private AmortizationBudgets() {}

    /** Starts a amortization budget in status proposed. */
    public static AmortizationBudget newAmortizationBudget(String code, String name) {
        return new AmortizationBudget(
                code,
                name,
                0,
                0.0,
                0,
                0.0,
                0,
                new HashMap<>(),
                "",
                0.0,
                AmortizationBudgetStatus.PROPOSED);
    }
}
