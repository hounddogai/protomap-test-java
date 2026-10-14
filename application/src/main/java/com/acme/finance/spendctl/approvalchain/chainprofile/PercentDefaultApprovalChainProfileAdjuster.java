package com.acme.finance.spendctl.approvalchain.chainprofile;

public record PercentDefaultApprovalChainProfileAdjuster(
        double percent) implements DefaultApprovalChainProfileModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DefaultApprovalChainProfile item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
