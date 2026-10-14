package com.acme.finance.credit.rating.audit;

import java.util.Map;

public record NameRatingCheckpointAdjuster(Map<String, Double> factors) implements RatingCheckpointModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(RatingCheckpoint item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
