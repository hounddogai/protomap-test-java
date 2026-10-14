package com.acme.finance.regreport.submission.adjustment;

public final class SubmissionBudgets {
    private SubmissionBudgets() {}

    /** Starts a submission budget in status draft. */
    public static SubmissionBudget newSubmissionBudget(String code, String title) {
        return new SubmissionBudget(code, title, 0, 0.0, 0, 0, 0, SubmissionBudgetStatus.DRAFT);
    }
}
