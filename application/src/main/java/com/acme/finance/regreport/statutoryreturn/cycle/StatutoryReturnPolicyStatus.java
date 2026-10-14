package com.acme.finance.regreport.statutoryreturn.cycle;

/** Where a statutory return policy is in its life cycle. */
public enum StatutoryReturnPolicyStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    StatutoryReturnPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
