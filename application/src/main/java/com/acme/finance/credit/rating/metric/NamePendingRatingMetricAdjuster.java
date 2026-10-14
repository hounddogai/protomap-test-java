package com.acme.finance.credit.rating.metric;

import java.util.Map;

public record NamePendingRatingMetricAdjuster(Map<String, Double> factors) implements PendingRatingMetricStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(PendingRatingMetric item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
