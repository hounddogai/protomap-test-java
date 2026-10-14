package com.acme.finance.credit.creditline.linegroup;

import java.util.ArrayList;
import java.util.HashMap;

public final class CreditLineBudgets {
    private CreditLineBudgets() {}

    /** Starts a credit line budget in status proposed. */
    public static CreditLineBudget newCreditLineBudget(String code, String title) {
        return new CreditLineBudget(
                code,
                title,
                0.0,
                0,
                0,
                "",
                new HashMap<>(),
                "",
                false,
                0,
                new ArrayList<>(),
                CreditLineBudgetStatus.PROPOSED);
    }
}
