package com.acme.finance.credit.rating.budget;

import java.util.ArrayList;

public final class BatchedRatingBudgets {
    private BatchedRatingBudgets() {}

    /** Starts a batched rating budget in status requested. */
    public static BatchedRatingBudget newBatchedRatingBudget(String code, String label) {
        return new BatchedRatingBudget(
                code,
                label,
                "",
                false,
                false,
                new ArrayList<>(),
                0,
                0,
                0,
                BatchedRatingBudgetStatus.REQUESTED);
    }
}
