package com.acme.finance.revrec.schedule.claim;

public record RegionalScheduleItemExpiresAtOffsetAdjuster(double weight) implements RegionalScheduleItemStep {
    @Override
    public String describe() {
        return String.format("plus expires at times %s", weight);
    }

    @Override
    public double adjust(RegionalScheduleItem item, double value) {
        return value + (double) item.getExpiresAt() * weight;
    }
}
