package com.acme.finance.revrec.schedule.allocation;

public record PercentScheduleTargetAdjuster(double percent) implements ScheduleTargetModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduleTarget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
