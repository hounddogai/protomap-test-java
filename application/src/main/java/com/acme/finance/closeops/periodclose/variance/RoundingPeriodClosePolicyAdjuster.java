package com.acme.finance.closeops.periodclose.variance;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPeriodClosePolicyAdjuster(double step) implements PeriodClosePolicyAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PeriodClosePolicy item, double value) {
        return Numbers.roundTo(value, step);
    }
}
