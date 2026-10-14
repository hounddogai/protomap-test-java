package com.acme.finance.leasing.amortization.policy;

/** Where a legacy amortization policy is in its life cycle. */
public enum LegacyAmortizationPolicyStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    LegacyAmortizationPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
