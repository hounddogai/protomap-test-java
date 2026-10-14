package com.acme.finance.spendctl.approvalchain.recorditem;

public record PercentApprovalChainPlanAdjuster(double percent) implements ApprovalChainPlanModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ApprovalChainPlan item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
