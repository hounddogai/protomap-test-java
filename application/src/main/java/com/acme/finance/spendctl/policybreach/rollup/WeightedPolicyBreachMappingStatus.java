package com.acme.finance.spendctl.policybreach.rollup;

/** Where a weighted policy breach mapping is in its life cycle. */
public enum WeightedPolicyBreachMappingStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    WeightedPolicyBreachMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
