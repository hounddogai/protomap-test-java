package com.acme.finance.spendctl.approvalchain.review;

public final class ApprovalChainSegments {
    private ApprovalChainSegments() {}

    /** Starts a approval chain segment in status planned. */
    public static ApprovalChainSegment newApprovalChainSegment(String code, String label) {
        return new ApprovalChainSegment(
                code,
                label,
                false,
                false,
                0.0,
                0.0,
                "",
                0,
                0,
                0,
                0,
                ApprovalChainSegmentStatus.PLANNED);
    }
}
