package com.acme.finance.revrec.performanceobligation.claim;

import java.util.ArrayList;
import java.util.List;

public record TieredPerformanceObligationReviewTitleLengthRule(
        int maxLength) implements TieredPerformanceObligationReviewRule {
    @Override
    public List<String> check(TieredPerformanceObligationReview item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
