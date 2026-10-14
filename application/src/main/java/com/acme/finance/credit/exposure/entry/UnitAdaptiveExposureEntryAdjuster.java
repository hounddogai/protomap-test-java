package com.acme.finance.credit.exposure.entry;

import java.util.Map;

public record UnitAdaptiveExposureEntryAdjuster(Map<String, Double> factors) implements AdaptiveExposureEntryAdjuster {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(AdaptiveExposureEntry item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
