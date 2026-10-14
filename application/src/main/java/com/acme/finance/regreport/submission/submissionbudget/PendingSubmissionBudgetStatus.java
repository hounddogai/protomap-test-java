package com.acme.finance.regreport.submission.submissionbudget;

/** Where a pending submission budget is in its life cycle. */
public enum PendingSubmissionBudgetStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PendingSubmissionBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
