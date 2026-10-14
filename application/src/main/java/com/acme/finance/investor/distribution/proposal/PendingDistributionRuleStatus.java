package com.acme.finance.investor.distribution.proposal;

/** Where a pending distribution rule is in its life cycle. */
public enum PendingDistributionRuleStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PendingDistributionRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
