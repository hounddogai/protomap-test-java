package com.acme.finance.spendctl.approvalchain.variance;

public record PercentApprovalChainBudgetAdjuster(double percent) implements ApprovalChainBudgetFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ApprovalChainBudget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
