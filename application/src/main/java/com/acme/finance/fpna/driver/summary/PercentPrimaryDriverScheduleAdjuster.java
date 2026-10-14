package com.acme.finance.fpna.driver.summary;

public record PercentPrimaryDriverScheduleAdjuster(double percent) implements PrimaryDriverScheduleAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimaryDriverSchedule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
