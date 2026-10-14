package com.acme.finance.fpna.driver.tier;

/** Where a pending driver rule is in its life cycle. */
public enum PendingDriverRuleStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PendingDriverRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
