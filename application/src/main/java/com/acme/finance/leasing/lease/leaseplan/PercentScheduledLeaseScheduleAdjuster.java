package com.acme.finance.leasing.lease.leaseplan;

public record PercentScheduledLeaseScheduleAdjuster(double percent) implements ScheduledLeaseScheduleFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduledLeaseSchedule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
