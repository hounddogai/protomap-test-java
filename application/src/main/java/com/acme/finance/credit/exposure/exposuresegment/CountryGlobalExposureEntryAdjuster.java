package com.acme.finance.credit.exposure.exposuresegment;

import java.util.Map;

public record CountryGlobalExposureEntryAdjuster(Map<String, Double> factors) implements GlobalExposureEntryModifier {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(GlobalExposureEntry item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
