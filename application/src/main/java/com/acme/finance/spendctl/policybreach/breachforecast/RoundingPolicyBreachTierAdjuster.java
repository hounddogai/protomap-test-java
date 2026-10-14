package com.acme.finance.spendctl.policybreach.breachforecast;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPolicyBreachTierAdjuster(double step) implements PolicyBreachTierModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PolicyBreachTier item, double value) {
        return Numbers.roundTo(value, step);
    }
}
