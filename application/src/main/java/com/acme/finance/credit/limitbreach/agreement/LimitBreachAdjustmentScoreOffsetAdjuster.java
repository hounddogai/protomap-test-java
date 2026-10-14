package com.acme.finance.credit.limitbreach.agreement;

public record LimitBreachAdjustmentScoreOffsetAdjuster(double weight) implements LimitBreachAdjustmentStep {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(LimitBreachAdjustment item, double value) {
        return value + item.getScore() * weight;
    }
}
