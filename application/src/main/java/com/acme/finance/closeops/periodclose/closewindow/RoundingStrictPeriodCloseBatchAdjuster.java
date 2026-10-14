package com.acme.finance.closeops.periodclose.closewindow;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictPeriodCloseBatchAdjuster(double step) implements StrictPeriodCloseBatchAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictPeriodCloseBatch item, double value) {
        return Numbers.roundTo(value, step);
    }
}
