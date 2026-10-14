package com.acme.finance.spendctl.spendlimit.limitpreference;

public record MinimumSpendLimitScoreAdjuster(double minimum) implements SpendLimitScoreAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SpendLimitScore item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
