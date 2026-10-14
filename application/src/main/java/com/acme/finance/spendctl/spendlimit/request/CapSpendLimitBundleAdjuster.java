package com.acme.finance.spendctl.spendlimit.request;

public record CapSpendLimitBundleAdjuster(double cap) implements SpendLimitBundleAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SpendLimitBundle item, double value) {
        return Math.min(value, cap);
    }
}
