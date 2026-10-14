package com.acme.finance.revrec.performanceobligation.window;

import java.util.Map;

public record TitlePerformanceObligationProfileAdjuster(
        Map<String, Double> factors) implements PerformanceObligationProfileModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(PerformanceObligationProfile item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
