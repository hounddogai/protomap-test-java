package com.acme.finance.taxops.filing.request;

public record FilingMetricWeightOffsetAdjuster(double weight) implements FilingMetricModifier {
    @Override
    public String describe() {
        return String.format("plus weight times %s", weight);
    }

    @Override
    public double adjust(FilingMetric item, double value) {
        return value + item.getWeight() * weight;
    }
}
