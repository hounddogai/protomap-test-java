package com.acme.finance.spendctl.policybreach.mapping;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPolicyBreachMappingAdjuster(double step) implements PolicyBreachMappingFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PolicyBreachMapping item, double value) {
        return Numbers.roundTo(value, step);
    }
}
