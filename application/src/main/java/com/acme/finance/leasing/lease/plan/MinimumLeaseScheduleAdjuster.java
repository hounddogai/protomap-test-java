package com.acme.finance.leasing.lease.plan;

public record MinimumLeaseScheduleAdjuster(double minimum) implements LeaseScheduleAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LeaseSchedule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
