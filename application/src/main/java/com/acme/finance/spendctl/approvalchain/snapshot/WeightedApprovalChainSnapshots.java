package com.acme.finance.spendctl.approvalchain.snapshot;

public final class WeightedApprovalChainSnapshots {
    private WeightedApprovalChainSnapshots() {}

    /** Starts a weighted approval chain snapshot in status proposed. */
    public static WeightedApprovalChainSnapshot newWeightedApprovalChainSnapshot(String code, String name) {
        return new WeightedApprovalChainSnapshot(
                code,
                name,
                "",
                0,
                0,
                0,
                "",
                "",
                0,
                WeightedApprovalChainSnapshotStatus.PROPOSED);
    }
}
