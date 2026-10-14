package com.acme.finance.regreport.validation.budget;

import java.util.Map;

public record TitleWeightedValidationCheckpointAdjuster(
        Map<String, Double> factors) implements WeightedValidationCheckpointAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(WeightedValidationCheckpoint item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
