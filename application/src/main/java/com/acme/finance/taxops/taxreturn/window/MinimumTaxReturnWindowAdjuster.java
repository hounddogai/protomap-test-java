package com.acme.finance.taxops.taxreturn.window;

public record MinimumTaxReturnWindowAdjuster(double minimum) implements TaxReturnWindowFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TaxReturnWindow item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
