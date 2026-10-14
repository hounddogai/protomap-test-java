package com.acme.finance.closeops.periodclose.rule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPeriodCloseRuleAdjuster(double step) implements PeriodCloseRuleModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PeriodCloseRule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
