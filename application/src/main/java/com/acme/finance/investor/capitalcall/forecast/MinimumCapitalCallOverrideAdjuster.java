package com.acme.finance.investor.capitalcall.forecast;

public record MinimumCapitalCallOverrideAdjuster(double minimum) implements CapitalCallOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CapitalCallOverride item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
