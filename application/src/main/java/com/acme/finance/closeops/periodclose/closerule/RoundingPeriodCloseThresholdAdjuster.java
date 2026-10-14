package com.acme.finance.closeops.periodclose.closerule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPeriodCloseThresholdAdjuster(double step) implements PeriodCloseThresholdModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PeriodCloseThreshold item, double value) {
        return Numbers.roundTo(value, step);
    }
}
