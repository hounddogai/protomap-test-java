package com.acme.finance.regreport.validation.validationmapping;

import java.util.Map;

public record RegionSeasonalValidationDigestAdjuster(
        Map<String, Double> factors) implements SeasonalValidationDigestFactor {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(SeasonalValidationDigest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
