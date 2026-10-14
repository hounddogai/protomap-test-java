package com.acme.finance.revrec.billing.metric;

public record CapLenientBillingMetricAdjuster(double cap) implements LenientBillingMetricModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientBillingMetric item, double value) {
        return Math.min(value, cap);
    }
}
