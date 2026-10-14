package com.acme.finance.closeops.elimination.threshold;

import java.util.ArrayList;
import java.util.List;

public record EliminationThresholdWeightRangeRule(double min, double max) implements EliminationThresholdRule {
    @Override
    public List<String> check(EliminationThreshold item) {
        double value = item.getWeight();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("weight %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
