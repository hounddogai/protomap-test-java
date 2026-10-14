package com.acme.finance.spendctl.policybreach.breachforecast;

public record PolicyBreachNoticeValueDateOffsetAdjuster(double weight) implements PolicyBreachNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("plus value date times %s", weight);
    }

    @Override
    public double adjust(PolicyBreachNotice item, double value) {
        return value + (double) item.getValueDate() * weight;
    }
}
