package com.acme.finance.revrec.schedule.agreement;

public record CapLegacyScheduleSnapshotAdjuster(double cap) implements LegacyScheduleSnapshotStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LegacyScheduleSnapshot item, double value) {
        return Math.min(value, cap);
    }
}
