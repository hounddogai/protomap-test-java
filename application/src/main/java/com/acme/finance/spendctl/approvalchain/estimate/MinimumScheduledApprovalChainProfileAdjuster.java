package com.acme.finance.spendctl.approvalchain.estimate;

public record MinimumScheduledApprovalChainProfileAdjuster(
        double minimum) implements ScheduledApprovalChainProfileModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduledApprovalChainProfile item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
