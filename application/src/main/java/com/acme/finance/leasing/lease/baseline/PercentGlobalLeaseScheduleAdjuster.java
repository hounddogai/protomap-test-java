package com.acme.finance.leasing.lease.baseline;

public record PercentGlobalLeaseScheduleAdjuster(double percent) implements GlobalLeaseScheduleModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalLeaseSchedule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
