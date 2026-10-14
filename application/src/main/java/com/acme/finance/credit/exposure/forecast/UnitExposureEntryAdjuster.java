package com.acme.finance.credit.exposure.forecast;

import java.util.Map;

public record UnitExposureEntryAdjuster(Map<String, Double> factors) implements ExposureEntryFactor {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(ExposureEntry item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
