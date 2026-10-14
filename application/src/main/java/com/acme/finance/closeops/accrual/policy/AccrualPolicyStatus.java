package com.acme.finance.closeops.accrual.policy;

/** Where a accrual policy is in its life cycle. */
public enum AccrualPolicyStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AccrualPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
