package com.acme.finance.closeops.periodclose.closeallocation;

public record MinimumScheduledPeriodCloseRecordAdjuster(double minimum) implements ScheduledPeriodCloseRecordStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduledPeriodCloseRecord item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
