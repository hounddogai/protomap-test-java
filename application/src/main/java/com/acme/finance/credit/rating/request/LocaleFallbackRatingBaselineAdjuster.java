package com.acme.finance.credit.rating.request;

import java.util.Map;

public record LocaleFallbackRatingBaselineAdjuster(
        Map<String, Double> factors) implements FallbackRatingBaselineFactor {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(FallbackRatingBaseline item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
