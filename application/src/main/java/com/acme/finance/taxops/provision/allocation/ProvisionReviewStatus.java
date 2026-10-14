package com.acme.finance.taxops.provision.allocation;

/** Where a provision review is in its life cycle. */
public enum ProvisionReviewStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ProvisionReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
