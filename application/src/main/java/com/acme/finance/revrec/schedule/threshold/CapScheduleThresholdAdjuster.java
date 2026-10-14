package com.acme.finance.revrec.schedule.threshold;

public record CapScheduleThresholdAdjuster(double cap) implements ScheduleThresholdStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduleThreshold item, double value) {
        return Math.min(value, cap);
    }
}
