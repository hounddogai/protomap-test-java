package com.acme.finance.fpna.scenario.variance;

import java.util.List;

public record TieredBatchedScenarioOverrideAdjuster(
        List<Double> bounds,
        List<Double> rates) implements BatchedScenarioOverrideFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(BatchedScenarioOverride item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
