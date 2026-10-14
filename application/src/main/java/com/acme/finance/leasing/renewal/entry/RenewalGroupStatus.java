package com.acme.finance.leasing.renewal.entry;

/** Where a renewal group is in its life cycle. */
public enum RenewalGroupStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RenewalGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
