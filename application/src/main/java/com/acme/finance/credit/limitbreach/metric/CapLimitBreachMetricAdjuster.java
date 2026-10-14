package com.acme.finance.credit.limitbreach.metric;

public record CapLimitBreachMetricAdjuster(double cap) implements LimitBreachMetricModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LimitBreachMetric item, double value) {
        return Math.min(value, cap);
    }
}
