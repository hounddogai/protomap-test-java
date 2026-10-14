package com.acme.finance.spendctl.approvalchain.overrideitem;

public record PercentManualApprovalChainClaimAdjuster(double percent) implements ManualApprovalChainClaimStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ManualApprovalChainClaim item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
