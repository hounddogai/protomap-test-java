package com.acme.finance.spendctl.approvalchain.cycle;

/** Where a batched approval chain cycle is in its life cycle. */
public enum BatchedApprovalChainCycleStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    BatchedApprovalChainCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
