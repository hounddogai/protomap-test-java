package com.acme.finance.leasing.renewal.schedule;

public record PercentRenewalScheduleAdjuster(double percent) implements RenewalScheduleFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RenewalSchedule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
