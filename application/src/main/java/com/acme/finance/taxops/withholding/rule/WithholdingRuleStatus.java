package com.acme.finance.taxops.withholding.rule;

/** Where a withholding rule is in its life cycle. */
public enum WithholdingRuleStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    WithholdingRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
