package com.acme.finance.spendctl.spendlimit.request;

public record SpendLimitBundleInterestRateOffsetAdjuster(double weight) implements SpendLimitBundleAdjuster {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(SpendLimitBundle item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
