package com.acme.finance.leasing.renewal.renewalpolicy;

/** Where a renewal bundle is in its life cycle. */
public enum RenewalBundleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RenewalBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
