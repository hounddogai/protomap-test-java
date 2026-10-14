package com.acme.finance.spendctl.approvalchain.checkpoint;

public final class ApprovalChainCheckpoints {
    private ApprovalChainCheckpoints() {}

    /** Starts a approval chain checkpoint in status created. */
    public static ApprovalChainCheckpoint newApprovalChainCheckpoint(String code, String name) {
        return new ApprovalChainCheckpoint(code, name, "", "", 0.0, 0, "", 0, 0, ApprovalChainCheckpointStatus.CREATED);
    }
}
