package com.acme.finance.investor.commitment.baseline;

/** Where a commitment budget is in its life cycle. */
public enum CommitmentBudgetStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    CommitmentBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
