package com.acme.finance.spendctl.approvalchain.chainassignment;

public final class ApprovalChainAdjustments {
    private ApprovalChainAdjustments() {}

    /** Starts a approval chain adjustment in status planned. */
    public static ApprovalChainAdjustment newApprovalChainAdjustment(String code, String title) {
        return new ApprovalChainAdjustment(
                code,
                title,
                "",
                "",
                "",
                0,
                0,
                0.0,
                0.0,
                0.0,
                ApprovalChainAdjustmentStatus.PLANNED);
    }
}
