package com.acme.finance.credit.rating.cycle;

import java.util.Map;

public record LocaleAdaptiveRatingMappingAdjuster(Map<String, Double> factors) implements AdaptiveRatingMappingStep {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(AdaptiveRatingMapping item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
