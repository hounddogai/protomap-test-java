package com.acme.finance.spendctl.spendlimit.rule;

public record PercentGlobalSpendLimitRequestAdjuster(double percent) implements GlobalSpendLimitRequestFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalSpendLimitRequest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
