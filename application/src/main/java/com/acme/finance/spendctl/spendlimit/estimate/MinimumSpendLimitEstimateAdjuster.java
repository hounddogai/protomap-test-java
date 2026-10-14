package com.acme.finance.spendctl.spendlimit.estimate;

public record MinimumSpendLimitEstimateAdjuster(double minimum) implements SpendLimitEstimateAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SpendLimitEstimate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
