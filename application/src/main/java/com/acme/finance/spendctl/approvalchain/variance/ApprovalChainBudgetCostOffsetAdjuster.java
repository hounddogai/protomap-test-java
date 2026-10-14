package com.acme.finance.spendctl.approvalchain.variance;

public record ApprovalChainBudgetCostOffsetAdjuster(double weight) implements ApprovalChainBudgetFactor {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(ApprovalChainBudget item, double value) {
        return value + item.getCost() * weight;
    }
}
