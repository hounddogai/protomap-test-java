package com.acme.finance.revrec.schedule.schedulenotice;

public record CapScheduleEntryAdjuster(double cap) implements ScheduleEntryFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduleEntry item, double value) {
        return Math.min(value, cap);
    }
}
