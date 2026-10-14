package com.acme.finance.credit.exposure.exposuresnapshot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledExposureSnapshotAdjuster(double step) implements ScheduledExposureSnapshotModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledExposureSnapshot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
