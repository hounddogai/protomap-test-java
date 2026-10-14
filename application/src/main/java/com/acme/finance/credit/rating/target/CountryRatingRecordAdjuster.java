package com.acme.finance.credit.rating.target;

import java.util.Map;

public record CountryRatingRecordAdjuster(Map<String, Double> factors) implements RatingRecordModifier {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(RatingRecord item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
