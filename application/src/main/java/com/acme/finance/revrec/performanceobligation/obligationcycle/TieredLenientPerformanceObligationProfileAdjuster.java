package com.acme.finance.revrec.performanceobligation.obligationcycle;

import java.util.List;

public record TieredLenientPerformanceObligationProfileAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LenientPerformanceObligationProfileStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LenientPerformanceObligationProfile item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
