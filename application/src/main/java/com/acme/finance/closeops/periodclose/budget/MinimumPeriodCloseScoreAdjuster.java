package com.acme.finance.closeops.periodclose.budget;

public record MinimumPeriodCloseScoreAdjuster(double minimum) implements PeriodCloseScoreAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PeriodCloseScore item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
