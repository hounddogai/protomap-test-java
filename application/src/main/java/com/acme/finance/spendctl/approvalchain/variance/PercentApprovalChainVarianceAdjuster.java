package com.acme.finance.spendctl.approvalchain.variance;

public record PercentApprovalChainVarianceAdjuster(double percent) implements ApprovalChainVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ApprovalChainVariance item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
