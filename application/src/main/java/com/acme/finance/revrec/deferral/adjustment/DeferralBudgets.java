package com.acme.finance.revrec.deferral.adjustment;

import java.util.HashMap;

public final class DeferralBudgets {
    private DeferralBudgets() {}

    /** Starts a deferral budget in status proposed. */
    public static DeferralBudget newDeferralBudget(String code, String title) {
        return new DeferralBudget(
                code,
                title,
                0,
                0.0,
                0,
                new HashMap<>(),
                0,
                0.0,
                "",
                0,
                "",
                DeferralBudgetStatus.PROPOSED);
    }
}
