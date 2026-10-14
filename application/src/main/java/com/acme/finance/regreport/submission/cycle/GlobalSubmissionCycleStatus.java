package com.acme.finance.regreport.submission.cycle;

/** Where a global submission cycle is in its life cycle. */
public enum GlobalSubmissionCycleStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    GlobalSubmissionCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
