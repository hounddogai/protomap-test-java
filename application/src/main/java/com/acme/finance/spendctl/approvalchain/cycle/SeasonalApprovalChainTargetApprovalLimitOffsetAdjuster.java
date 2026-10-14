package com.acme.finance.spendctl.approvalchain.cycle;

public record SeasonalApprovalChainTargetApprovalLimitOffsetAdjuster(
        double weight) implements SeasonalApprovalChainTargetFactor {
    @Override
    public String describe() {
        return String.format("plus approval limit times %s", weight);
    }

    @Override
    public double adjust(SeasonalApprovalChainTarget item, double value) {
        return value + item.getApprovalLimit() * weight;
    }
}
