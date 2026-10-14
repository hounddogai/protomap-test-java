package com.acme.finance.closeops.elimination.variance;

import java.util.ArrayList;
import java.util.List;

public record WeightedEliminationVarianceFloorValueRangeRule(
        double min,
        double max) implements WeightedEliminationVarianceRule {
    @Override
    public List<String> check(WeightedEliminationVariance item) {
        double value = item.getFloorValue();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("floor value %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
