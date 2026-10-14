package com.acme.finance.investor.capitalcall.milestone;

public record MinimumCapitalCallBatchAdjuster(double minimum) implements CapitalCallBatchFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CapitalCallBatch item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
