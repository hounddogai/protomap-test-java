package com.acme.finance.spendctl.approvalchain.review;

/** One step of the approval chain review calculation. */
public interface ApprovalChainReviewAdjuster {
    String describe();

    double adjust(ApprovalChainReview item, double value);
}
