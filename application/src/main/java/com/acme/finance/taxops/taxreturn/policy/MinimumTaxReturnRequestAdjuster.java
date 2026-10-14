package com.acme.finance.taxops.taxreturn.policy;

public record MinimumTaxReturnRequestAdjuster(double minimum) implements TaxReturnRequestAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TaxReturnRequest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
