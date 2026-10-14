package com.acme.finance.credit.covenant.metric;

/** Where a covenant rule is in its life cycle. */
public enum CovenantRuleStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    CovenantRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
