package com.acme.finance.spendctl.spendlimit.target;

public record PercentSpendLimitTargetAdjuster(double percent) implements SpendLimitTargetModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SpendLimitTarget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
