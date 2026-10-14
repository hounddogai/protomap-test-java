package com.acme.finance.spendctl.approvalchain.snapshot;

public final class PendingApprovalChainReviews {
    private PendingApprovalChainReviews() {}

    /** Starts a pending approval chain review in status proposed. */
    public static PendingApprovalChainReview newPendingApprovalChainReview(String code, String name) {
        return new PendingApprovalChainReview(
                code,
                name,
                0.0,
                0.0,
                0.0,
                0.0,
                0,
                0.0,
                "",
                0,
                0.0,
                PendingApprovalChainReviewStatus.PROPOSED);
    }
}
