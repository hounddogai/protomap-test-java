package com.acme.finance.cashmgmt.cashposition.rule;

public record MinimumCashPositionBundleAdjuster(double minimum) implements CashPositionBundleModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CashPositionBundle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
