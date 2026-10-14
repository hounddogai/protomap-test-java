package com.acme.finance.spendctl.spendlimit.window;

public record PercentSpendLimitWindowAdjuster(double percent) implements SpendLimitWindowAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SpendLimitWindow item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
