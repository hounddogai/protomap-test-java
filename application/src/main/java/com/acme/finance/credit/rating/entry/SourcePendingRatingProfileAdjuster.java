package com.acme.finance.credit.rating.entry;

import java.util.Map;

public record SourcePendingRatingProfileAdjuster(Map<String, Double> factors) implements PendingRatingProfileModifier {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(PendingRatingProfile item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
