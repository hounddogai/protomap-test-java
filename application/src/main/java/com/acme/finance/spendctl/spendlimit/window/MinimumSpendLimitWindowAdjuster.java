package com.acme.finance.spendctl.spendlimit.window;

public record MinimumSpendLimitWindowAdjuster(double minimum) implements SpendLimitWindowAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SpendLimitWindow item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
