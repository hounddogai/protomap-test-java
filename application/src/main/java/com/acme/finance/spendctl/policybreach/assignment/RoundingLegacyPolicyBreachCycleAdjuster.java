package com.acme.finance.spendctl.policybreach.assignment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLegacyPolicyBreachCycleAdjuster(double step) implements LegacyPolicyBreachCycleStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LegacyPolicyBreachCycle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
