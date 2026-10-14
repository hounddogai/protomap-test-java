package com.acme.finance.investor.capitalcall.agreement;

public record MinimumCapitalCallWindowAdjuster(double minimum) implements CapitalCallWindowAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CapitalCallWindow item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
