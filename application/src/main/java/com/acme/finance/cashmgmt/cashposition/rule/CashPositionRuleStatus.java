package com.acme.finance.cashmgmt.cashposition.rule;

/** Where a cash position rule is in its life cycle. */
public enum CashPositionRuleStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    CashPositionRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
