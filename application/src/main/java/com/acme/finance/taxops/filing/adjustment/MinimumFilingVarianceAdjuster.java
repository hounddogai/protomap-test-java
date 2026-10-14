package com.acme.finance.taxops.filing.adjustment;

public record MinimumFilingVarianceAdjuster(double minimum) implements FilingVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FilingVariance item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
