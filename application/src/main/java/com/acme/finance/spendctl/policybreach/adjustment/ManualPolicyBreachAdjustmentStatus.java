package com.acme.finance.spendctl.policybreach.adjustment;

/** Where a manual policy breach adjustment is in its life cycle. */
public enum ManualPolicyBreachAdjustmentStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ManualPolicyBreachAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
