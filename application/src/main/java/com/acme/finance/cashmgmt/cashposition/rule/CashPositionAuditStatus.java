package com.acme.finance.cashmgmt.cashposition.rule;

/** Where a cash position audit is in its life cycle. */
public enum CashPositionAuditStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    CashPositionAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
