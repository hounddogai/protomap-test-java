package com.acme.finance.taxops.filing.filingmanifest;

public record MinimumGlobalFilingBatchAdjuster(double minimum) implements GlobalFilingBatchFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(GlobalFilingBatch item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
