package com.acme.finance.credit.limitbreach.request;

public record PercentLimitBreachRuleAdjuster(double percent) implements LimitBreachRuleAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LimitBreachRule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
