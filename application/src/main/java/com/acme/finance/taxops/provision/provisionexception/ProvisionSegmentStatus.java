package com.acme.finance.taxops.provision.provisionexception;

/** Where a provision segment is in its life cycle. */
public enum ProvisionSegmentStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ProvisionSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
