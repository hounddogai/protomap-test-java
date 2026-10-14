package com.acme.finance.spendctl.spendlimit.window;

public record MinimumSpendLimitGroupAdjuster(double minimum) implements SpendLimitGroupModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SpendLimitGroup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
