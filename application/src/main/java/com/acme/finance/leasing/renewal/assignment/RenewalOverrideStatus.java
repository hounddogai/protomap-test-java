package com.acme.finance.leasing.renewal.assignment;

/** Where a renewal override is in its life cycle. */
public enum RenewalOverrideStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RenewalOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
