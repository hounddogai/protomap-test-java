package com.acme.finance.credit.rating.cycle;

import java.util.Map;

public record TitleAdaptiveRatingCycleAdjuster(Map<String, Double> factors) implements AdaptiveRatingCycleAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(AdaptiveRatingCycle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
