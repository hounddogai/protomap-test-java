package com.acme.finance.closeops.periodclose.rule;

/** Where a period close notice is in its life cycle. */
public enum PeriodCloseNoticeStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PeriodCloseNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
