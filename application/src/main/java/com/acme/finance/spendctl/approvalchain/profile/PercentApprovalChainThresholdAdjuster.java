package com.acme.finance.spendctl.approvalchain.profile;

public record PercentApprovalChainThresholdAdjuster(double percent) implements ApprovalChainThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ApprovalChainThreshold item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
