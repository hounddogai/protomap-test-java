package com.acme.finance.spendctl.policybreach.forecast;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPolicyBreachAllocationAdjuster(double step) implements PolicyBreachAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PolicyBreachAllocation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
