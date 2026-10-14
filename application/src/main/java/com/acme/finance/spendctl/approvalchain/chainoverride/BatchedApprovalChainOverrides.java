package com.acme.finance.spendctl.approvalchain.chainoverride;

public final class BatchedApprovalChainOverrides {
    private BatchedApprovalChainOverrides() {}

    /** Starts a batched approval chain override in status created. */
    public static BatchedApprovalChainOverride newBatchedApprovalChainOverride(String code, String title) {
        return new BatchedApprovalChainOverride(
                code,
                title,
                0,
                0,
                0.0,
                "",
                0,
                BatchedApprovalChainOverrideStatus.CREATED);
    }
}
