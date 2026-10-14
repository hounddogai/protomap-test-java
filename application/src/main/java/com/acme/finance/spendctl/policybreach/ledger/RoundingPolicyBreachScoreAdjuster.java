package com.acme.finance.spendctl.policybreach.ledger;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPolicyBreachScoreAdjuster(double step) implements PolicyBreachScoreStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PolicyBreachScore item, double value) {
        return Numbers.roundTo(value, step);
    }
}
