package com.acme.finance.spendctl.approvalchain.summary;

public record MinimumGlobalApprovalChainAdjustmentAdjuster(
        double minimum) implements GlobalApprovalChainAdjustmentAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(GlobalApprovalChainAdjustment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
