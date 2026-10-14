package com.acme.finance.spendctl.approvalchain.summary;

public final class CappedApprovalChainCheckpoints {
    private CappedApprovalChainCheckpoints() {}

    /** Starts a capped approval chain checkpoint in status proposed. */
    public static CappedApprovalChainCheckpoint newCappedApprovalChainCheckpoint(String code, String label) {
        return new CappedApprovalChainCheckpoint(
                code,
                label,
                0,
                0,
                0,
                0.0,
                0.0,
                0,
                0.0,
                CappedApprovalChainCheckpointStatus.PROPOSED);
    }
}
