package com.acme.finance.regreport.submission.budget;

public final class TieredSubmissionBudgets {
    private TieredSubmissionBudgets() {}

    /** Starts a tiered submission budget in status new. */
    public static TieredSubmissionBudget newTieredSubmissionBudget(String code, String name) {
        return new TieredSubmissionBudget(code, name, "", false, "", 0, 0.0, "", 0.0, TieredSubmissionBudgetStatus.NEW);
    }
}
