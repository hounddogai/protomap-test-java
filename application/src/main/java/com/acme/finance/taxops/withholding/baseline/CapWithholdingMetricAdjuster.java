package com.acme.finance.taxops.withholding.baseline;

public record CapWithholdingMetricAdjuster(double cap) implements WithholdingMetricStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WithholdingMetric item, double value) {
        return Math.min(value, cap);
    }
}
