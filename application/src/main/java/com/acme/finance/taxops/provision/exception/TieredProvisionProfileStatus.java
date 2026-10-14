package com.acme.finance.taxops.provision.exception;

/** Where a tiered provision profile is in its life cycle. */
public enum TieredProvisionProfileStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    TieredProvisionProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
