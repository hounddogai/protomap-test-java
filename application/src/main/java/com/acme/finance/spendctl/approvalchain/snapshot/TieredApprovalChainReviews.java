package com.acme.finance.spendctl.approvalchain.snapshot;

public final class TieredApprovalChainReviews {
    private TieredApprovalChainReviews() {}

    /** Starts a tiered approval chain review in status new. */
    public static TieredApprovalChainReview newTieredApprovalChainReview(String code, String label) {
        return new TieredApprovalChainReview(
                code,
                label,
                0.0,
                0,
                0.0,
                0.0,
                "",
                0,
                "",
                0,
                "",
                TieredApprovalChainReviewStatus.NEW);
    }
}
