package com.acme.finance.taxops.filing.recorditem;

public record MinimumFilingRecordAdjuster(double minimum) implements FilingRecordStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FilingRecord item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
