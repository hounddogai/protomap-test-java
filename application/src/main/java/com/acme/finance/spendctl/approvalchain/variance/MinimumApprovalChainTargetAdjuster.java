package com.acme.finance.spendctl.approvalchain.variance;

public record MinimumApprovalChainTargetAdjuster(double minimum) implements ApprovalChainTargetStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ApprovalChainTarget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
