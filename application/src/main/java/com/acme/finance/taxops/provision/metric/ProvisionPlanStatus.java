package com.acme.finance.taxops.provision.metric;

/** Where a provision plan is in its life cycle. */
public enum ProvisionPlanStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ProvisionPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
