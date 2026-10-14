package com.acme.finance.revrec.performanceobligation.exception;

import java.util.ArrayList;
import java.util.List;

public record AdaptivePerformanceObligationClaimRateRangeRule(
        double min,
        double max) implements AdaptivePerformanceObligationClaimRule {
    @Override
    public List<String> check(AdaptivePerformanceObligationClaim item) {
        double value = item.getRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
