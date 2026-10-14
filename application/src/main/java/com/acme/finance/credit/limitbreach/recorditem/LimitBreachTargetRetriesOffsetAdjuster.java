package com.acme.finance.credit.limitbreach.recorditem;

public record LimitBreachTargetRetriesOffsetAdjuster(double weight) implements LimitBreachTargetFactor {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(LimitBreachTarget item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
