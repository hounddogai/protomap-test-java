package com.acme.finance.investor.distribution.review;

import java.util.ArrayList;
import java.util.List;

public record StrictDistributionReviewRequiredChecksumRule(String message) implements StrictDistributionReviewRule {
    @Override
    public List<String> check(StrictDistributionReview item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
