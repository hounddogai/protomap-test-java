package com.acme.finance.revrec.schedule.agreement;

public record CapScheduleSnapshotAdjuster(double cap) implements ScheduleSnapshotStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduleSnapshot item, double value) {
        return Math.min(value, cap);
    }
}
