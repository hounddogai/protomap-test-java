package com.acme.finance.credit.limitbreach.baseline;

public record LimitBreachBaselineUpdatedAtOffsetAdjuster(double weight) implements LimitBreachBaselineFactor {
    @Override
    public String describe() {
        return String.format("plus updated at times %s", weight);
    }

    @Override
    public double adjust(LimitBreachBaseline item, double value) {
        return value + (double) item.getUpdatedAt() * weight;
    }
}
