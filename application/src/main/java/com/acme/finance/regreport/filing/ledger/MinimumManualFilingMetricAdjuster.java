package com.acme.finance.regreport.filing.ledger;

public record MinimumManualFilingMetricAdjuster(double minimum) implements ManualFilingMetricModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ManualFilingMetric item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
