package com.acme.finance.spendctl.policybreach.breachforecast;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPolicyBreachProfileAdjuster(double step) implements PolicyBreachProfileAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PolicyBreachProfile item, double value) {
        return Numbers.roundTo(value, step);
    }
}
