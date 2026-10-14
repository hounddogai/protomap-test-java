package com.acme.finance.leasing.rightofuse.budget;

import java.util.HashMap;

public final class TieredRightOfUseBudgets {
    private TieredRightOfUseBudgets() {}

    /** Starts a tiered right of use budget in status created. */
    public static TieredRightOfUseBudget newTieredRightOfUseBudget(String code, String title) {
        return new TieredRightOfUseBudget(
                code,
                title,
                new HashMap<>(),
                false,
                0.0,
                0.0,
                TieredRightOfUseBudgetStatus.CREATED);
    }
}
