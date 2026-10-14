package com.acme.finance.closeops.periodclose.rule;

public record MinimumPeriodCloseTierAdjuster(double minimum) implements PeriodCloseTierFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PeriodCloseTier item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
