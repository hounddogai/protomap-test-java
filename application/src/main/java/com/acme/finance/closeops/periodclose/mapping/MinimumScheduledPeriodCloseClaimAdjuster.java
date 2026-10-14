package com.acme.finance.closeops.periodclose.mapping;

public record MinimumScheduledPeriodCloseClaimAdjuster(double minimum) implements ScheduledPeriodCloseClaimAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduledPeriodCloseClaim item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
