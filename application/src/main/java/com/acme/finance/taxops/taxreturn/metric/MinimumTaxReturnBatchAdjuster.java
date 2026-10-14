package com.acme.finance.taxops.taxreturn.metric;

public record MinimumTaxReturnBatchAdjuster(double minimum) implements TaxReturnBatchStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TaxReturnBatch item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
