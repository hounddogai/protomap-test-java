package com.acme.finance.spendctl.approvalchain.review;

public record PercentApprovalChainReviewAdjuster(double percent) implements ApprovalChainReviewAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ApprovalChainReview item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
