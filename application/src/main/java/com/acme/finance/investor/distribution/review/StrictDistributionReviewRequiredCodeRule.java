package com.acme.finance.investor.distribution.review;

import java.util.ArrayList;
import java.util.List;

public record StrictDistributionReviewRequiredCodeRule(String message) implements StrictDistributionReviewRule {
    @Override
    public List<String> check(StrictDistributionReview item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
