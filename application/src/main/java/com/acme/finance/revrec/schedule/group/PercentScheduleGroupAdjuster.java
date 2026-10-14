package com.acme.finance.revrec.schedule.group;

public record PercentScheduleGroupAdjuster(double percent) implements ScheduleGroupStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduleGroup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
