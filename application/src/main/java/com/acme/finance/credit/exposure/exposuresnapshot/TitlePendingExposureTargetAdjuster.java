package com.acme.finance.credit.exposure.exposuresnapshot;

import java.util.Map;

public record TitlePendingExposureTargetAdjuster(Map<String, Double> factors) implements PendingExposureTargetAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(PendingExposureTarget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
