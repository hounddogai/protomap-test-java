package com.acme.finance.regreport.submission.budget;

/** Where a tiered submission budget is in its life cycle. */
public enum TieredSubmissionBudgetStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    TieredSubmissionBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
