package com.acme.finance.spendctl.approvalchain.variance;

public record PercentApprovalChainExceptionAdjuster(double percent) implements ApprovalChainExceptionStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ApprovalChainException item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
