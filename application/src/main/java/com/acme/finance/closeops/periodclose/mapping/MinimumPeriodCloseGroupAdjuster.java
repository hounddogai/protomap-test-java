package com.acme.finance.closeops.periodclose.mapping;

public record MinimumPeriodCloseGroupAdjuster(double minimum) implements PeriodCloseGroupStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PeriodCloseGroup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
