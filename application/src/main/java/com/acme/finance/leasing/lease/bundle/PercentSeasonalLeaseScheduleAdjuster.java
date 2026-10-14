package com.acme.finance.leasing.lease.bundle;

public record PercentSeasonalLeaseScheduleAdjuster(double percent) implements SeasonalLeaseScheduleModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SeasonalLeaseSchedule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
