package com.acme.finance.spendctl.approvalchain.variance;

public record ApprovalChainTargetFloorValueOffsetAdjuster(double weight) implements ApprovalChainTargetStep {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(ApprovalChainTarget item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
