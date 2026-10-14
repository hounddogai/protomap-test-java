package com.acme.finance.revrec.schedule.item;

public record ScheduleItemDurationMinutesOffsetAdjuster(double weight) implements ScheduleItemModifier {
    @Override
    public String describe() {
        return String.format("plus duration minutes times %s", weight);
    }

    @Override
    public double adjust(ScheduleItem item, double value) {
        return value + (double) item.getDurationMinutes() * weight;
    }
}
