package com.acme.finance.investor.nav.threshold;

public record WeightedNavThresholdLimitOffsetAdjuster(double weight) implements WeightedNavThresholdStep {
    @Override
    public String describe() {
        return String.format("plus limit times %s", weight);
    }

    @Override
    public double adjust(WeightedNavThreshold item, double value) {
        return value + (double) item.getLimit() * weight;
    }
}
