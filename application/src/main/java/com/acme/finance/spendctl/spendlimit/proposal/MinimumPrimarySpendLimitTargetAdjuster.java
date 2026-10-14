package com.acme.finance.spendctl.spendlimit.proposal;

public record MinimumPrimarySpendLimitTargetAdjuster(double minimum) implements PrimarySpendLimitTargetStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PrimarySpendLimitTarget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
