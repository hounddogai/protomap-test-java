package com.acme.finance.spendctl.policybreach.overrideitem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPolicyBreachRecordAdjuster(double step) implements PolicyBreachRecordStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PolicyBreachRecord item, double value) {
        return Numbers.roundTo(value, step);
    }
}
