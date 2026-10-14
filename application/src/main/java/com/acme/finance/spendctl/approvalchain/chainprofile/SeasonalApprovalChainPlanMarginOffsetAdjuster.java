package com.acme.finance.spendctl.approvalchain.chainprofile;

public record SeasonalApprovalChainPlanMarginOffsetAdjuster(
        double weight) implements SeasonalApprovalChainPlanAdjuster {
    @Override
    public String describe() {
        return String.format("plus margin times %s", weight);
    }

    @Override
    public double adjust(SeasonalApprovalChainPlan item, double value) {
        return value + item.getMargin() * weight;
    }
}
