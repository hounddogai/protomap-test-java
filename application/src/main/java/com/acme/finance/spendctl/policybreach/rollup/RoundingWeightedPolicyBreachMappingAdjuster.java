package com.acme.finance.spendctl.policybreach.rollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedPolicyBreachMappingAdjuster(double step) implements WeightedPolicyBreachMappingFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedPolicyBreachMapping item, double value) {
        return Numbers.roundTo(value, step);
    }
}
