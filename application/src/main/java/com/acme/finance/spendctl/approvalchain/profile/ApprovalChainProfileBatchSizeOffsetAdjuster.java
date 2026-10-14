package com.acme.finance.spendctl.approvalchain.profile;

public record ApprovalChainProfileBatchSizeOffsetAdjuster(double weight) implements ApprovalChainProfileStep {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(ApprovalChainProfile item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
