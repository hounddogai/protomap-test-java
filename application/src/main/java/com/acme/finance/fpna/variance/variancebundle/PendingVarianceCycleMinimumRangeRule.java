package com.acme.finance.fpna.variance.variancebundle;

import java.util.ArrayList;
import java.util.List;

public record PendingVarianceCycleMinimumRangeRule(double min, double max) implements PendingVarianceCycleRule {
    @Override
    public List<String> check(PendingVarianceCycle item) {
        double value = item.getMinimum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("minimum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
