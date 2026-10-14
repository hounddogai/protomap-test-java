package com.acme.finance.leasing.renewal.summary;

/** Where a renewal allocation is in its life cycle. */
public enum RenewalAllocationStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RenewalAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
