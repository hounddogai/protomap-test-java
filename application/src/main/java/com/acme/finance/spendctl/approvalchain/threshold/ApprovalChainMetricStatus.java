package com.acme.finance.spendctl.approvalchain.threshold;

/** Where a approval chain metric is in its life cycle. */
public enum ApprovalChainMetricStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ApprovalChainMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
