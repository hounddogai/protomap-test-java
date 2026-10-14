package com.acme.finance.spendctl.policybreach.forecast;

/** Where a capped policy breach adjustment is in its life cycle. */
public enum CappedPolicyBreachAdjustmentStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    CappedPolicyBreachAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
