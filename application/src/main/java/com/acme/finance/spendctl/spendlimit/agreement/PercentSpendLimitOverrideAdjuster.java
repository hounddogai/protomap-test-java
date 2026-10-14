package com.acme.finance.spendctl.spendlimit.agreement;

public record PercentSpendLimitOverrideAdjuster(double percent) implements SpendLimitOverrideFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SpendLimitOverride item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
