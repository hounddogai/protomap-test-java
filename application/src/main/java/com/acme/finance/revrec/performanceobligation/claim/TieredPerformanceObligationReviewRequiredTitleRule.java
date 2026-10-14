package com.acme.finance.revrec.performanceobligation.claim;

import java.util.ArrayList;
import java.util.List;

public record TieredPerformanceObligationReviewRequiredTitleRule(
        String message) implements TieredPerformanceObligationReviewRule {
    @Override
    public List<String> check(TieredPerformanceObligationReview item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
