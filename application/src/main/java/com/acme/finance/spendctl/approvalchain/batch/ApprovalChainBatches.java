package com.acme.finance.spendctl.approvalchain.batch;

public final class ApprovalChainBatches {
    private ApprovalChainBatches() {}

    /** Starts a approval chain batch in status requested. */
    public static ApprovalChainBatch newApprovalChainBatch(String code, String title) {
        return new ApprovalChainBatch(code, title, 0.0, 0, 0, "", ApprovalChainBatchStatus.REQUESTED);
    }
}
