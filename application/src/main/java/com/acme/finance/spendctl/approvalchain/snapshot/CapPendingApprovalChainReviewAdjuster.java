package com.acme.finance.spendctl.approvalchain.snapshot;

public record CapPendingApprovalChainReviewAdjuster(double cap) implements PendingApprovalChainReviewAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingApprovalChainReview item, double value) {
        return Math.min(value, cap);
    }
}
