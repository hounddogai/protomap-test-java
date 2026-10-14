package com.acme.finance.leasing.lease.exception;

public record MinimumScheduledLeaseEstimateAdjuster(double minimum) implements ScheduledLeaseEstimateModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduledLeaseEstimate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
