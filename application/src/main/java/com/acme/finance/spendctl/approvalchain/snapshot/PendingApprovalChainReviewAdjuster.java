package com.acme.finance.spendctl.approvalchain.snapshot;

/** One step of the pending approval chain review calculation. */
public interface PendingApprovalChainReviewAdjuster {
    String describe();

    double adjust(PendingApprovalChainReview item, double value);
}
