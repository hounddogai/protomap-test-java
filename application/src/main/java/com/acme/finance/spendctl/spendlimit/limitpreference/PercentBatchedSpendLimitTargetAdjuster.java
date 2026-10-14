package com.acme.finance.spendctl.spendlimit.limitpreference;

public record PercentBatchedSpendLimitTargetAdjuster(double percent) implements BatchedSpendLimitTargetModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedSpendLimitTarget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
