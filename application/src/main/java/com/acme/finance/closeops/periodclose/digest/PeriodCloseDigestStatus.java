package com.acme.finance.closeops.periodclose.digest;

/** Where a period close digest is in its life cycle. */
public enum PeriodCloseDigestStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PeriodCloseDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
