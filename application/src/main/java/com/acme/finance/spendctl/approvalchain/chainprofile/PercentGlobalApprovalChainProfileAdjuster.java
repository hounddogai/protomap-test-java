package com.acme.finance.spendctl.approvalchain.chainprofile;

public record PercentGlobalApprovalChainProfileAdjuster(double percent) implements GlobalApprovalChainProfileAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalApprovalChainProfile item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
