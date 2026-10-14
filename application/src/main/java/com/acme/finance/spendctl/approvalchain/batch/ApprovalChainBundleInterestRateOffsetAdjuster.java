package com.acme.finance.spendctl.approvalchain.batch;

public record ApprovalChainBundleInterestRateOffsetAdjuster(double weight) implements ApprovalChainBundleAdjuster {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(ApprovalChainBundle item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
