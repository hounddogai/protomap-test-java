package com.acme.finance.credit.limitbreach.estimate;

public record StrictLimitBreachEstimateRetriesOffsetAdjuster(double weight) implements StrictLimitBreachEstimateStep {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(StrictLimitBreachEstimate item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
