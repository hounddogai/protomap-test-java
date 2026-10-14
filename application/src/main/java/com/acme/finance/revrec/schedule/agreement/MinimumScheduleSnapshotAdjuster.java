package com.acme.finance.revrec.schedule.agreement;

public record MinimumScheduleSnapshotAdjuster(double minimum) implements ScheduleSnapshotStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduleSnapshot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
