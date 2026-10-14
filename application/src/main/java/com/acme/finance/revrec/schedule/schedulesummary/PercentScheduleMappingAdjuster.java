package com.acme.finance.revrec.schedule.schedulesummary;

public record PercentScheduleMappingAdjuster(double percent) implements ScheduleMappingStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduleMapping item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
