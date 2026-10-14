package com.acme.finance.investor.distribution.review;

import java.util.ArrayList;
import java.util.List;

public record StrictDistributionReviewVersionRangeRule(int min, int max) implements StrictDistributionReviewRule {
    @Override
    public List<String> check(StrictDistributionReview item) {
        int value = item.getVersion();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("version %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
