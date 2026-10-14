package com.acme.finance.revrec.performanceobligation.obligationcycle;

import java.util.Map;

public record NameLenientPerformanceObligationProfileAdjuster(
        Map<String, Double> factors) implements LenientPerformanceObligationProfileStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(LenientPerformanceObligationProfile item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
