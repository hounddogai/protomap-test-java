package com.acme.finance.closeops.periodclose.agreement;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLenientPeriodCloseRuleAdjuster(double step) implements LenientPeriodCloseRuleModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LenientPeriodCloseRule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
