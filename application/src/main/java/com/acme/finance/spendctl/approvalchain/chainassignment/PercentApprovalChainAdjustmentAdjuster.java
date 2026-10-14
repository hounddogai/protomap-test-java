package com.acme.finance.spendctl.approvalchain.chainassignment;

public record PercentApprovalChainAdjustmentAdjuster(double percent) implements ApprovalChainAdjustmentAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ApprovalChainAdjustment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
