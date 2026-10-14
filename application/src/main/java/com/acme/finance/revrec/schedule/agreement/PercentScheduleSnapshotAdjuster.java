package com.acme.finance.revrec.schedule.agreement;

public record PercentScheduleSnapshotAdjuster(double percent) implements ScheduleSnapshotStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduleSnapshot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
