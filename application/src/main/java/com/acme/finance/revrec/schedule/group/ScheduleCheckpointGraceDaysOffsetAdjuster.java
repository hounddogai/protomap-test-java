package com.acme.finance.revrec.schedule.group;

public record ScheduleCheckpointGraceDaysOffsetAdjuster(double weight) implements ScheduleCheckpointStep {
    @Override
    public String describe() {
        return String.format("plus grace days times %s", weight);
    }

    @Override
    public double adjust(ScheduleCheckpoint item, double value) {
        return value + (double) item.getGraceDays() * weight;
    }
}
