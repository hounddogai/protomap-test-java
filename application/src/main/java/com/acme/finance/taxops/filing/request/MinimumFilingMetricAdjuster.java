package com.acme.finance.taxops.filing.request;

public record MinimumFilingMetricAdjuster(double minimum) implements FilingMetricModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FilingMetric item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
