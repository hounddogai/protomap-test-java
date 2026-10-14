package com.acme.finance.spendctl.spendlimit.estimate;

public record PercentSpendLimitEstimateAdjuster(double percent) implements SpendLimitEstimateAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SpendLimitEstimate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
