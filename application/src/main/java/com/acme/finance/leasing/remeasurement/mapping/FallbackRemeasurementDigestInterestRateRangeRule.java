package com.acme.finance.leasing.remeasurement.mapping;

import java.util.ArrayList;
import java.util.List;

public record FallbackRemeasurementDigestInterestRateRangeRule(
        double min,
        double max) implements FallbackRemeasurementDigestRule {
    @Override
    public List<String> check(FallbackRemeasurementDigest item) {
        double value = item.getInterestRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("interest rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
