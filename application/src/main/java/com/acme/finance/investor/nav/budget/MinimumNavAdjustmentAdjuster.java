package com.acme.finance.investor.nav.budget;

public record MinimumNavAdjustmentAdjuster(double minimum) implements NavAdjustmentStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(NavAdjustment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
