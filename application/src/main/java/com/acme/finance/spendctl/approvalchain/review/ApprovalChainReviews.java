package com.acme.finance.spendctl.approvalchain.review;

public final class ApprovalChainReviews {
    private ApprovalChainReviews() {}

    /** Starts a approval chain review in status new. */
    public static ApprovalChainReview newApprovalChainReview(String code, String title) {
        return new ApprovalChainReview(code, title, 0, "", "", "", "", ApprovalChainReviewStatus.NEW);
    }
}
