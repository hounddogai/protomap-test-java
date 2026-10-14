package com.acme.finance.spendctl.approvalchain.snapshot;

public record MinimumPendingApprovalChainReviewAdjuster(double minimum) implements PendingApprovalChainReviewAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingApprovalChainReview item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
