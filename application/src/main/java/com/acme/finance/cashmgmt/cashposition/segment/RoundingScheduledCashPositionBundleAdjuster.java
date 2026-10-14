package com.acme.finance.cashmgmt.cashposition.segment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledCashPositionBundleAdjuster(double step) implements ScheduledCashPositionBundleStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledCashPositionBundle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
