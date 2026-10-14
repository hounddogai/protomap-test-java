package com.acme.finance.spendctl.policybreach.audit;

public record PolicyBreachRuleScoreOffsetAdjuster(double weight) implements PolicyBreachRuleStep {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(PolicyBreachRule item, double value) {
        return value + item.getScore() * weight;
    }
}
