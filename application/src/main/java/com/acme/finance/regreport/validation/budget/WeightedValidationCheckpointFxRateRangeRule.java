package com.acme.finance.regreport.validation.budget;

import java.util.ArrayList;
import java.util.List;

public record WeightedValidationCheckpointFxRateRangeRule(
        double min,
        double max) implements WeightedValidationCheckpointRule {
    @Override
    public List<String> check(WeightedValidationCheckpoint item) {
        double value = item.getFxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("fx rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
