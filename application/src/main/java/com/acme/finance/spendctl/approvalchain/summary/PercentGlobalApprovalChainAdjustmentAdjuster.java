package com.acme.finance.spendctl.approvalchain.summary;

public record PercentGlobalApprovalChainAdjustmentAdjuster(
        double percent) implements GlobalApprovalChainAdjustmentAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalApprovalChainAdjustment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
