package com.acme.finance.closeops.accrual.rule;

/** Where a default accrual rule is in its life cycle. */
public enum DefaultAccrualRuleStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    DefaultAccrualRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
