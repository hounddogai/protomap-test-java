package com.acme.finance.regreport.filing.snapshot;

public record MinimumLenientFilingWindowAdjuster(double minimum) implements LenientFilingWindowAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LenientFilingWindow item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
