package com.acme.finance.investor.nav.navcheckpoint;

import java.util.Map;

public record LocaleWeightedNavCheckpointAdjuster(Map<String, Double> factors) implements WeightedNavCheckpointStep {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(WeightedNavCheckpoint item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
