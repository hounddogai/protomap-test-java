package com.acme.finance.regreport.submission.adjustment;

/** Where a submission budget is in its life cycle. */
public enum SubmissionBudgetStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    SubmissionBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
