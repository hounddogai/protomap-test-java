package com.acme.finance.closeops.periodclose.variance;

public record MinimumPeriodCloseVarianceAdjuster(double minimum) implements PeriodCloseVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PeriodCloseVariance item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
