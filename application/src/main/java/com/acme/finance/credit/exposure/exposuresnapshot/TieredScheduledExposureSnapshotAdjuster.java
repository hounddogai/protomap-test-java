package com.acme.finance.credit.exposure.exposuresnapshot;

import java.util.List;

public record TieredScheduledExposureSnapshotAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ScheduledExposureSnapshotModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ScheduledExposureSnapshot item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
