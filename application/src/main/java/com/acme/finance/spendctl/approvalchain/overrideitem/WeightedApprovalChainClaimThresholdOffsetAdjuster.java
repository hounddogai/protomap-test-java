package com.acme.finance.spendctl.approvalchain.overrideitem;

public record WeightedApprovalChainClaimThresholdOffsetAdjuster(
        double weight) implements WeightedApprovalChainClaimFactor {
    @Override
    public String describe() {
        return String.format("plus threshold times %s", weight);
    }

    @Override
    public double adjust(WeightedApprovalChainClaim item, double value) {
        return value + item.getThreshold() * weight;
    }
}
