package com.acme.finance.leasing.lease.bundle;

public record CapSeasonalLeaseScheduleAdjuster(double cap) implements SeasonalLeaseScheduleModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SeasonalLeaseSchedule item, double value) {
        return Math.min(value, cap);
    }
}
