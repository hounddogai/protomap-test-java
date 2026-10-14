package com.acme.finance.credit.rating.ratingwindow;

import java.util.Map;

public record CountryAdaptiveRatingRecordAdjuster(Map<String, Double> factors) implements AdaptiveRatingRecordStep {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(AdaptiveRatingRecord item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
