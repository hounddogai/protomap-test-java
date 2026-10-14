package com.acme.finance.credit.rating.entry;

import java.util.Map;

public record TitleRatingEntryAdjuster(Map<String, Double> factors) implements RatingEntryAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(RatingEntry item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
