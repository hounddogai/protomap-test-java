package com.acme.finance.fpna.driver.tier;

public record PendingDriverRuleScoreOffsetAdjuster(double weight) implements PendingDriverRuleStep {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(PendingDriverRule item, double value) {
        return value + item.getScore() * weight;
    }
}
