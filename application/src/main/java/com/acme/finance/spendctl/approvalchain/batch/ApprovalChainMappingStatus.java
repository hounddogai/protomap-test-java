package com.acme.finance.spendctl.approvalchain.batch;

/** Where a approval chain mapping is in its life cycle. */
public enum ApprovalChainMappingStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ApprovalChainMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
