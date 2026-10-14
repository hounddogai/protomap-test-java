package com.acme.finance.revrec.performanceobligation.obligationsegment;

import java.util.ArrayList;
import java.util.List;

public record StrictPerformanceObligationCheckpointCeilingRangeRule(
        double min,
        double max) implements StrictPerformanceObligationCheckpointRule {
    @Override
    public List<String> check(StrictPerformanceObligationCheckpoint item) {
        double value = item.getCeiling();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ceiling %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
