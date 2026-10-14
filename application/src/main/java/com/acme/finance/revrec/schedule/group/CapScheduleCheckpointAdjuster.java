package com.acme.finance.revrec.schedule.group;

public record CapScheduleCheckpointAdjuster(double cap) implements ScheduleCheckpointStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduleCheckpoint item, double value) {
        return Math.min(value, cap);
    }
}
