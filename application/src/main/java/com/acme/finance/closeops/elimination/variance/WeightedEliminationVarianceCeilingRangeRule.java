package com.acme.finance.closeops.elimination.variance;

import java.util.ArrayList;
import java.util.List;

public record WeightedEliminationVarianceCeilingRangeRule(
        double min,
        double max) implements WeightedEliminationVarianceRule {
    @Override
    public List<String> check(WeightedEliminationVariance item) {
        double value = item.getCeiling();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ceiling %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
