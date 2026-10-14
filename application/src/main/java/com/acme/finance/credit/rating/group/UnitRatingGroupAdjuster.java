package com.acme.finance.credit.rating.group;

import java.util.Map;

public record UnitRatingGroupAdjuster(Map<String, Double> factors) implements RatingGroupFactor {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(RatingGroup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
