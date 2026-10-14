package com.acme.finance.credit.limitbreach.bundle;

public record LimitBreachBundleCostOffsetAdjuster(double weight) implements LimitBreachBundleFactor {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(LimitBreachBundle item, double value) {
        return value + item.getCost() * weight;
    }
}
