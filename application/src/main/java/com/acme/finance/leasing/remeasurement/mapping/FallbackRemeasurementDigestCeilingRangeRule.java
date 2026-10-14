package com.acme.finance.leasing.remeasurement.mapping;

import java.util.ArrayList;
import java.util.List;

public record FallbackRemeasurementDigestCeilingRangeRule(
        double min,
        double max) implements FallbackRemeasurementDigestRule {
    @Override
    public List<String> check(FallbackRemeasurementDigest item) {
        double value = item.getCeiling();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ceiling %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
