package com.acme.finance.leasing.lease.notice;

public record MinimumLeaseMilestoneAdjuster(double minimum) implements LeaseMilestoneAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LeaseMilestone item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
