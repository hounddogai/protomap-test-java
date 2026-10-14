package com.acme.finance.investor.allocation.metric;

public record AllocationMetricRetriesOffsetAdjuster(double weight) implements AllocationMetricModifier {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(AllocationMetric item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
