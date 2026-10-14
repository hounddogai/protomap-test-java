package com.acme.finance.closeops.periodclose.window;

public record MinimumPeriodCloseExceptionAdjuster(double minimum) implements PeriodCloseExceptionStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PeriodCloseException item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
