package com.acme.finance.closeops.periodclose.summary;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPeriodCloseSummaryAdjuster(double step) implements PeriodCloseSummaryFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PeriodCloseSummary item, double value) {
        return Numbers.roundTo(value, step);
    }
}
