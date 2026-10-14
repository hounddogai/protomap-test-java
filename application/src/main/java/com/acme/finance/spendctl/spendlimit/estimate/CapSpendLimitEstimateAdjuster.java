package com.acme.finance.spendctl.spendlimit.estimate;

public record CapSpendLimitEstimateAdjuster(double cap) implements SpendLimitEstimateAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SpendLimitEstimate item, double value) {
        return Math.min(value, cap);
    }
}
