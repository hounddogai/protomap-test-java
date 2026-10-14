package com.acme.finance.leasing.lease.leaseplan;

public record ScheduledLeaseScheduleWeightOffsetAdjuster(double weight) implements ScheduledLeaseScheduleFactor {
    @Override
    public String describe() {
        return String.format("plus weight times %s", weight);
    }

    @Override
    public double adjust(ScheduledLeaseSchedule item, double value) {
        return value + item.getWeight() * weight;
    }
}
