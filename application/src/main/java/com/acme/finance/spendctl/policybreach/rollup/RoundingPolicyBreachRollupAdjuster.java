package com.acme.finance.spendctl.policybreach.rollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPolicyBreachRollupAdjuster(double step) implements PolicyBreachRollupStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PolicyBreachRollup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
