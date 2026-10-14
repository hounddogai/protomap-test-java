package com.acme.finance.regreport.submission.submissionbudget;

import java.util.HashMap;

public final class PendingSubmissionBudgets {
    private PendingSubmissionBudgets() {}

    /** Starts a pending submission budget in status created. */
    public static PendingSubmissionBudget newPendingSubmissionBudget(String code, String label) {
        return new PendingSubmissionBudget(
                code,
                label,
                "",
                "",
                new HashMap<>(),
                "",
                0.0,
                0.0,
                0,
                PendingSubmissionBudgetStatus.CREATED);
    }
}
