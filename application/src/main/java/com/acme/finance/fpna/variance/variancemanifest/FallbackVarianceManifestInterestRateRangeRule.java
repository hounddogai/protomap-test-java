package com.acme.finance.fpna.variance.variancemanifest;

import java.util.ArrayList;
import java.util.List;

public record FallbackVarianceManifestInterestRateRangeRule(
        double min,
        double max) implements FallbackVarianceManifestRule {
    @Override
    public List<String> check(FallbackVarianceManifest item) {
        double value = item.getInterestRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("interest rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
