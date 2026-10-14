package com.acme.finance.spendctl.approvalchain.profile;

/** Where a approval chain allocation is in its life cycle. */
public enum ApprovalChainAllocationStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ApprovalChainAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
