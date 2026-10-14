package com.acme.finance.spendctl.approvalchain.overrideitem;

public final class ApprovalChainSnapshots {
    private ApprovalChainSnapshots() {}

    /** Starts a approval chain snapshot in status idle. */
    public static ApprovalChainSnapshot newApprovalChainSnapshot(String code, String label) {
        return new ApprovalChainSnapshot(code, label, "", 0, 0, 0.0, "", 0, false, ApprovalChainSnapshotStatus.IDLE);
    }
}
