package com.acme.finance.leasing.lease.notice;

public record MinimumLeaseOverrideAdjuster(double minimum) implements LeaseOverrideStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LeaseOverride item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
