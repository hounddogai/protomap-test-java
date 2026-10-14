package com.acme.finance.spendctl.approvalchain.variance;

public record ApprovalChainVarianceExpiresAtOffsetAdjuster(double weight) implements ApprovalChainVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("plus expires at times %s", weight);
    }

    @Override
    public double adjust(ApprovalChainVariance item, double value) {
        return value + (double) item.getExpiresAt() * weight;
    }
}
