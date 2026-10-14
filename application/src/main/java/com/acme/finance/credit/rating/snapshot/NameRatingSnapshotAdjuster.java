package com.acme.finance.credit.rating.snapshot;

import java.util.Map;

public record NameRatingSnapshotAdjuster(Map<String, Double> factors) implements RatingSnapshotStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(RatingSnapshot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
