package com.acme.finance.revrec.schedule.schedulenotice;

public record ScheduleEntryDurationMinutesOffsetAdjuster(double weight) implements ScheduleEntryFactor {
    @Override
    public String describe() {
        return String.format("plus duration minutes times %s", weight);
    }

    @Override
    public double adjust(ScheduleEntry item, double value) {
        return value + (double) item.getDurationMinutes() * weight;
    }
}
