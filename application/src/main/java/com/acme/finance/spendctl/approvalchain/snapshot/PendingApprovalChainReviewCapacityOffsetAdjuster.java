package com.acme.finance.spendctl.approvalchain.snapshot;

public record PendingApprovalChainReviewCapacityOffsetAdjuster(
        double weight) implements PendingApprovalChainReviewAdjuster {
    @Override
    public String describe() {
        return String.format("plus capacity times %s", weight);
    }

    @Override
    public double adjust(PendingApprovalChainReview item, double value) {
        return value + (double) item.getCapacity() * weight;
    }
}
