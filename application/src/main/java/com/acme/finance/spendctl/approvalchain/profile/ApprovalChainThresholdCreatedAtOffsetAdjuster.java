package com.acme.finance.spendctl.approvalchain.profile;

public record ApprovalChainThresholdCreatedAtOffsetAdjuster(double weight) implements ApprovalChainThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("plus created at times %s", weight);
    }

    @Override
    public double adjust(ApprovalChainThreshold item, double value) {
        return value + (double) item.getCreatedAt() * weight;
    }
}
