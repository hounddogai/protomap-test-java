package com.acme.finance.spendctl.policybreach.manualbreachwindow;

/** Where a tiered policy breach score is in its life cycle. */
public enum TieredPolicyBreachScoreStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    TieredPolicyBreachScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
