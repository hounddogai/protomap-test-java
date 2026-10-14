package com.acme.finance.taxops.nexus.bundle;

import java.util.List;

public record TieredAdaptiveNexusBundleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements AdaptiveNexusBundleAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(AdaptiveNexusBundle item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
