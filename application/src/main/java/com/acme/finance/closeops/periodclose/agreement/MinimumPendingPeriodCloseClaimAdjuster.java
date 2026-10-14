package com.acme.finance.closeops.periodclose.agreement;

public record MinimumPendingPeriodCloseClaimAdjuster(double minimum) implements PendingPeriodCloseClaimStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingPeriodCloseClaim item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
