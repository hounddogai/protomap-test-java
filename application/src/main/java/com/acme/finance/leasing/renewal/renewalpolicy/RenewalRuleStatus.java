package com.acme.finance.leasing.renewal.renewalpolicy;

/** Where a renewal rule is in its life cycle. */
public enum RenewalRuleStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RenewalRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
