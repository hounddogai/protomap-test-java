package com.acme.finance.spendctl.spendlimit.limitpreference;

public record MinimumBatchedSpendLimitTargetAdjuster(double minimum) implements BatchedSpendLimitTargetModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedSpendLimitTarget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
