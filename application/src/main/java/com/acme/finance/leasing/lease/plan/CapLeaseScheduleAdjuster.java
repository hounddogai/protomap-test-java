package com.acme.finance.leasing.lease.plan;

public record CapLeaseScheduleAdjuster(double cap) implements LeaseScheduleAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LeaseSchedule item, double value) {
        return Math.min(value, cap);
    }
}
