package com.acme.finance.spendctl.approvalchain.variance;

public record CapApprovalChainVarianceAdjuster(double cap) implements ApprovalChainVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ApprovalChainVariance item, double value) {
        return Math.min(value, cap);
    }
}
