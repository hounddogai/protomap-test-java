package com.acme.finance.spendctl.spendlimit.agreement;

public record MinimumSpendLimitOverrideAdjuster(double minimum) implements SpendLimitOverrideFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SpendLimitOverride item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
