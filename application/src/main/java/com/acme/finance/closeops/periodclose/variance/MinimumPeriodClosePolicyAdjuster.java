package com.acme.finance.closeops.periodclose.variance;

public record MinimumPeriodClosePolicyAdjuster(double minimum) implements PeriodClosePolicyAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PeriodClosePolicy item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
