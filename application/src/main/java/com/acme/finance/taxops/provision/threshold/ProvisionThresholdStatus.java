package com.acme.finance.taxops.provision.threshold;

/** Where a provision threshold is in its life cycle. */
public enum ProvisionThresholdStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ProvisionThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
