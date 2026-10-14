package com.acme.finance.revrec.schedule.allocation;

public record CapScheduleTargetAdjuster(double cap) implements ScheduleTargetModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduleTarget item, double value) {
        return Math.min(value, cap);
    }
}
