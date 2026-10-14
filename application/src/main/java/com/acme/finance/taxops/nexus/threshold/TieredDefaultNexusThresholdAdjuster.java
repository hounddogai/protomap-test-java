package com.acme.finance.taxops.nexus.threshold;

import java.util.List;

public record TieredDefaultNexusThresholdAdjuster(
        List<Double> bounds,
        List<Double> rates) implements DefaultNexusThresholdStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(DefaultNexusThreshold item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
