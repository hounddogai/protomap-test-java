package com.acme.finance.spendctl.approvalchain.snapshot;

/** Where a weighted approval chain snapshot is in its life cycle. */
public enum WeightedApprovalChainSnapshotStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    WeightedApprovalChainSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
