package com.acme.finance.spendctl.policybreach.adjustment;

/** Where a capped policy breach metric is in its life cycle. */
public enum CappedPolicyBreachMetricStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    CappedPolicyBreachMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
