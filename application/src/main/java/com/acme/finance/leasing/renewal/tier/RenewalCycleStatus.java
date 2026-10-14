package com.acme.finance.leasing.renewal.tier;

/** Where a renewal cycle is in its life cycle. */
public enum RenewalCycleStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RenewalCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
