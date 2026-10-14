package com.acme.finance.investor.fund.budget;

import java.util.HashMap;

public final class FundBudgets {
    private FundBudgets() {}

    /** Starts a fund budget in status open. */
    public static FundBudget newFundBudget(String code, String label) {
        return new FundBudget(code, label, 0.0, 0.0, new HashMap<>(), "", 0.0, 0, "", "", 0, FundBudgetStatus.OPEN);
    }
}
