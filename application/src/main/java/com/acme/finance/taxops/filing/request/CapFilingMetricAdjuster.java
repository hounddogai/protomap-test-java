package com.acme.finance.taxops.filing.request;

public record CapFilingMetricAdjuster(double cap) implements FilingMetricModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FilingMetric item, double value) {
        return Math.min(value, cap);
    }
}
