package com.acme.finance.fpna.variance.threshold;

import java.util.ArrayList;
import java.util.List;

public record PrimaryVarianceThresholdInterestRateRangeRule(
        double min,
        double max) implements PrimaryVarianceThresholdRule {
    @Override
    public List<String> check(PrimaryVarianceThreshold item) {
        double value = item.getInterestRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("interest rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
