package com.acme.finance.closeops.periodclose.closerule;

/** Where a capped period close rule is in its life cycle. */
public enum CappedPeriodCloseRuleStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    CappedPeriodCloseRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
