package com.acme.finance.cashmgmt.cashposition.rule;

/** Where a cash position agreement is in its life cycle. */
public enum CashPositionAgreementStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    CashPositionAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
