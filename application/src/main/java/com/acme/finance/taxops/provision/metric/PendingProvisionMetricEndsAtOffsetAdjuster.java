package com.acme.finance.taxops.provision.metric;

public record PendingProvisionMetricEndsAtOffsetAdjuster(double weight) implements PendingProvisionMetricStep {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(PendingProvisionMetric item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
