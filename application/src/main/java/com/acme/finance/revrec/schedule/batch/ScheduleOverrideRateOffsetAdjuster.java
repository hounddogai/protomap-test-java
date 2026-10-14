package com.acme.finance.revrec.schedule.batch;

public record ScheduleOverrideRateOffsetAdjuster(double weight) implements ScheduleOverrideStep {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(ScheduleOverride item, double value) {
        return value + item.getRate() * weight;
    }
}
