package com.acme.finance.fpna.variance.variancethreshold;

import java.util.ArrayList;
import java.util.List;

public record ScheduledVarianceThresholdMaximumRangeRule(
        double min,
        double max) implements ScheduledVarianceThresholdRule {
    @Override
    public List<String> check(ScheduledVarianceThreshold item) {
        double value = item.getMaximum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("maximum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
