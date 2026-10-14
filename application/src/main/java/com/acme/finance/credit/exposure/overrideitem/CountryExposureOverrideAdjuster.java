package com.acme.finance.credit.exposure.overrideitem;

import java.util.Map;

public record CountryExposureOverrideAdjuster(Map<String, Double> factors) implements ExposureOverrideFactor {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(ExposureOverride item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
