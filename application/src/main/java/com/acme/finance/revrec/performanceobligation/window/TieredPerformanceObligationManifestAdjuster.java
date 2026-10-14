package com.acme.finance.revrec.performanceobligation.window;

import java.util.List;

public record TieredPerformanceObligationManifestAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PerformanceObligationManifestStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PerformanceObligationManifest item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
