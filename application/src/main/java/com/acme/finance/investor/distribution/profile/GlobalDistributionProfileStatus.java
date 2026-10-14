package com.acme.finance.investor.distribution.profile;

/** Where a global distribution profile is in its life cycle. */
public enum GlobalDistributionProfileStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    GlobalDistributionProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
