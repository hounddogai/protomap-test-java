package com.acme.finance.credit.exposure.exposuresnapshot;

import java.util.Map;

public record LabelRegionalExposureSnapshotAdjuster(
        Map<String, Double> factors) implements RegionalExposureSnapshotFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(RegionalExposureSnapshot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
