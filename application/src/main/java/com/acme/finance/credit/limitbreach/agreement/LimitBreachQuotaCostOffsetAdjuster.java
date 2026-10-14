package com.acme.finance.credit.limitbreach.agreement;

public record LimitBreachQuotaCostOffsetAdjuster(double weight) implements LimitBreachQuotaFactor {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(LimitBreachQuota item, double value) {
        return value + item.getCost() * weight;
    }
}
