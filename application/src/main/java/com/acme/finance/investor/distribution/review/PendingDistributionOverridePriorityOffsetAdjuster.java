package com.acme.finance.investor.distribution.review;

public record PendingDistributionOverridePriorityOffsetAdjuster(
        double weight) implements PendingDistributionOverrideStep {
    @Override
    public String describe() {
        return String.format("plus priority times %s", weight);
    }

    @Override
    public double adjust(PendingDistributionOverride item, double value) {
        return value + (double) item.getPriority() * weight;
    }
}
