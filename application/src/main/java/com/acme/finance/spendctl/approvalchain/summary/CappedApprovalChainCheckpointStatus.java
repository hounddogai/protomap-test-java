package com.acme.finance.spendctl.approvalchain.summary;

/** Where a capped approval chain checkpoint is in its life cycle. */
public enum CappedApprovalChainCheckpointStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    CappedApprovalChainCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
