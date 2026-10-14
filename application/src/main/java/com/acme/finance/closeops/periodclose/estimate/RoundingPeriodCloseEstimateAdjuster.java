package com.acme.finance.closeops.periodclose.estimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPeriodCloseEstimateAdjuster(double step) implements PeriodCloseEstimateFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PeriodCloseEstimate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
