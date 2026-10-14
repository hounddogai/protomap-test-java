package com.acme.finance.spendctl.policybreach.breachforecast;

/** Where a policy breach target is in its life cycle. */
public enum PolicyBreachTargetStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PolicyBreachTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
