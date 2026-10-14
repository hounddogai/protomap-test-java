package com.acme.finance.revrec.performanceobligation.segment;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationTierRequiredReviewerRule(String message) implements PerformanceObligationTierRule {
    @Override
    public List<String> check(PerformanceObligationTier item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
