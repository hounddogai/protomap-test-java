package com.acme.finance.credit.rating.agreement;

import java.util.Map;

public record RegionPendingRatingRequestAdjuster(Map<String, Double> factors) implements PendingRatingRequestAdjuster {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(PendingRatingRequest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
