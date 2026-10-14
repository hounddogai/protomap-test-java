package com.acme.finance.revrec.schedule.variance;

public record ScheduleSlotUpdatedAtOffsetAdjuster(double weight) implements ScheduleSlotAdjuster {
    @Override
    public String describe() {
        return String.format("plus updated at times %s", weight);
    }

    @Override
    public double adjust(ScheduleSlot item, double value) {
        return value + (double) item.getUpdatedAt() * weight;
    }
}
