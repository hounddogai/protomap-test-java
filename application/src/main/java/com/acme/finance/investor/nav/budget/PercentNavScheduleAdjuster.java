package com.acme.finance.investor.nav.budget;

public record PercentNavScheduleAdjuster(double percent) implements NavScheduleAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(NavSchedule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
