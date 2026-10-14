package com.acme.finance.closeops.periodclose.budget;

/** Where a period close score is in its life cycle. */
public enum PeriodCloseScoreStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PeriodCloseScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
