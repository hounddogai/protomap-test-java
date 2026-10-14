package com.acme.finance.cashmgmt.cashposition.agreement;

/** Where a scheduled cash position agreement is in its life cycle. */
public enum ScheduledCashPositionAgreementStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ScheduledCashPositionAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
