package com.acme.finance.spendctl.policybreach.breachforecast;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPolicyBreachTargetAdjuster(double step) implements PolicyBreachTargetStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PolicyBreachTarget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
