package com.acme.finance.closeops.elimination.quota;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingEliminationRuleAdjuster(double step) implements EliminationRuleStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(EliminationRule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
