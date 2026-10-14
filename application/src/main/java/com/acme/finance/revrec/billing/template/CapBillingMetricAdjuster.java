package com.acme.finance.revrec.billing.template;

public record CapBillingMetricAdjuster(double cap) implements BillingMetricAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BillingMetric item, double value) {
        return Math.min(value, cap);
    }
}
