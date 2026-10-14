package com.acme.finance.leasing.renewal.summary;

/** Where a legacy renewal cycle is in its life cycle. */
public enum LegacyRenewalCycleStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    LegacyRenewalCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
