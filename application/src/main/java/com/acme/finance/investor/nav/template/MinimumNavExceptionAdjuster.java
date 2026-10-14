package com.acme.finance.investor.nav.template;

public record MinimumNavExceptionAdjuster(double minimum) implements NavExceptionAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(NavException item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
