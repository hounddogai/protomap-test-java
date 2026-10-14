package com.acme.finance.spendctl.approvalchain.profile;

public record PercentApprovalChainProfileAdjuster(double percent) implements ApprovalChainProfileStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ApprovalChainProfile item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
