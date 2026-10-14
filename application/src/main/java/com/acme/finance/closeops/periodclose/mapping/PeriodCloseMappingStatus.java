package com.acme.finance.closeops.periodclose.mapping;

/** Where a period close mapping is in its life cycle. */
public enum PeriodCloseMappingStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PeriodCloseMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
