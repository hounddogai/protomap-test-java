package com.acme.finance.spendctl.policybreach.ledger;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPolicyBreachAdjustmentAdjuster(double step) implements PolicyBreachAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PolicyBreachAdjustment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
