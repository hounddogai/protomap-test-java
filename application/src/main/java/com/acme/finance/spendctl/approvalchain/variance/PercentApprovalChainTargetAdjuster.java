package com.acme.finance.spendctl.approvalchain.variance;

public record PercentApprovalChainTargetAdjuster(double percent) implements ApprovalChainTargetStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ApprovalChainTarget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
