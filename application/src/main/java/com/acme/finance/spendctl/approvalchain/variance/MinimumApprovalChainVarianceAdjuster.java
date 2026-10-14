package com.acme.finance.spendctl.approvalchain.variance;

public record MinimumApprovalChainVarianceAdjuster(double minimum) implements ApprovalChainVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ApprovalChainVariance item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
