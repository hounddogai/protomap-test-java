package com.acme.finance.closeops.periodclose.allocation;

/** Where a period close preference is in its life cycle. */
public enum PeriodClosePreferenceStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    PeriodClosePreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
