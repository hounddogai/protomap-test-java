package com.acme.finance.revrec.schedule.agreement;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLegacyScheduleSnapshotAdjuster(double step) implements LegacyScheduleSnapshotStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LegacyScheduleSnapshot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
