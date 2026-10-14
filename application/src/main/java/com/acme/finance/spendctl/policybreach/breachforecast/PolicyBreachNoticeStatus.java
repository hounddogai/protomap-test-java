package com.acme.finance.spendctl.policybreach.breachforecast;

/** Where a policy breach notice is in its life cycle. */
public enum PolicyBreachNoticeStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PolicyBreachNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
