package com.acme.finance.revrec.schedule.agreement;

public record MinimumLegacyScheduleSnapshotAdjuster(double minimum) implements LegacyScheduleSnapshotStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LegacyScheduleSnapshot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
