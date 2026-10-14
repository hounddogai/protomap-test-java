package com.acme.finance.regreport.filing.variance;

/** Where a filing policy is in its life cycle. */
public enum FilingPolicyStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    FilingPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
