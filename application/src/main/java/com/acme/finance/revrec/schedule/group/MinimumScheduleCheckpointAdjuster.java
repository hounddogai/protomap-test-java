package com.acme.finance.revrec.schedule.group;

public record MinimumScheduleCheckpointAdjuster(double minimum) implements ScheduleCheckpointStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduleCheckpoint item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
