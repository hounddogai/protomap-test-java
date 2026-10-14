package com.acme.finance.revrec.billing.metric;

public record LenientBillingMetricQuantityOffsetAdjuster(double weight) implements LenientBillingMetricModifier {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(LenientBillingMetric item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
