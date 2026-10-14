package com.acme.finance.leasing.renewal.group;

/** Where a tiered renewal group is in its life cycle. */
public enum TieredRenewalGroupStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    TieredRenewalGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
