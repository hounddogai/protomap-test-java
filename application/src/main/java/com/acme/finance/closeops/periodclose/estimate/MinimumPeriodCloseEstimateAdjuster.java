package com.acme.finance.closeops.periodclose.estimate;

public record MinimumPeriodCloseEstimateAdjuster(double minimum) implements PeriodCloseEstimateFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PeriodCloseEstimate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
