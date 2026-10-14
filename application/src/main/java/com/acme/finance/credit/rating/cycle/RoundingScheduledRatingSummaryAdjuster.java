package com.acme.finance.credit.rating.cycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledRatingSummaryAdjuster(double step) implements ScheduledRatingSummaryStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledRatingSummary item, double value) {
        return Numbers.roundTo(value, step);
    }
}
