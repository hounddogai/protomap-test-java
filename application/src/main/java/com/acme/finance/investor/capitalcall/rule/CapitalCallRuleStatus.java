package com.acme.finance.investor.capitalcall.rule;

/** Where a capital call rule is in its life cycle. */
public enum CapitalCallRuleStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    CapitalCallRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
