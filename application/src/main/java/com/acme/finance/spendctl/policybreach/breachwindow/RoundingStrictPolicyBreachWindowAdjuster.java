package com.acme.finance.spendctl.policybreach.breachwindow;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictPolicyBreachWindowAdjuster(double step) implements StrictPolicyBreachWindowModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictPolicyBreachWindow item, double value) {
        return Numbers.roundTo(value, step);
    }
}
