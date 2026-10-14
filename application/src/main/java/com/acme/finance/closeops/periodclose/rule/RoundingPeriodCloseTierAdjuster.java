package com.acme.finance.closeops.periodclose.rule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPeriodCloseTierAdjuster(double step) implements PeriodCloseTierFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PeriodCloseTier item, double value) {
        return Numbers.roundTo(value, step);
    }
}
