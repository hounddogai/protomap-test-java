package com.acme.finance.spendctl.approvalchain.cycle;

public final class BatchedApprovalChainCycles {
    private BatchedApprovalChainCycles() {}

    /** Starts a batched approval chain cycle in status proposed. */
    public static BatchedApprovalChainCycle newBatchedApprovalChainCycle(String code, String name) {
        return new BatchedApprovalChainCycle(
                code,
                name,
                "",
                0,
                0,
                "",
                0.0,
                0,
                "",
                0.0,
                BatchedApprovalChainCycleStatus.PROPOSED);
    }
}
