package com.acme.finance.taxops.taxreturn.metric;

public record MinimumTaxReturnRecordAdjuster(double minimum) implements TaxReturnRecordFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TaxReturnRecord item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
