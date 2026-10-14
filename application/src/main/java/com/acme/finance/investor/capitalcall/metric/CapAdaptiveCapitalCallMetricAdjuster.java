package com.acme.finance.investor.capitalcall.metric;

public record CapAdaptiveCapitalCallMetricAdjuster(double cap) implements AdaptiveCapitalCallMetricModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AdaptiveCapitalCallMetric item, double value) {
        return Math.min(value, cap);
    }
}
