package com.acme.finance.leasing.lease.baseline;

public record CapGlobalLeaseScheduleAdjuster(double cap) implements GlobalLeaseScheduleModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(GlobalLeaseSchedule item, double value) {
        return Math.min(value, cap);
    }
}
