package com.acme.finance.spendctl.spendlimit.estimate;

public record CapSpendLimitMetricAdjuster(double cap) implements SpendLimitMetricStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SpendLimitMetric item, double value) {
        return Math.min(value, cap);
    }
}
