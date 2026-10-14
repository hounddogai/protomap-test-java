package com.acme.finance.spendctl.approvalchain.chainassignment;

public record ApprovalChainAdjustmentScoreOffsetAdjuster(double weight) implements ApprovalChainAdjustmentAdjuster {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(ApprovalChainAdjustment item, double value) {
        return value + item.getScore() * weight;
    }
}
