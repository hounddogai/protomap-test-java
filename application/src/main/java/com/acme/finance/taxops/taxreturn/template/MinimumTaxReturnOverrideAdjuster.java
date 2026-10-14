package com.acme.finance.taxops.taxreturn.template;

public record MinimumTaxReturnOverrideAdjuster(double minimum) implements TaxReturnOverrideStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TaxReturnOverride item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
