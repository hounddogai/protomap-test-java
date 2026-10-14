package com.acme.finance.credit.creditline.budget;

public record MinimumPrimaryCreditLineWindowAdjuster(double minimum) implements PrimaryCreditLineWindowStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PrimaryCreditLineWindow item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
