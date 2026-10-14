package com.acme.finance.credit.limitbreach.request;

public record MinimumLimitBreachRuleAdjuster(double minimum) implements LimitBreachRuleAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LimitBreachRule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
