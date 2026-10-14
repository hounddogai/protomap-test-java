package com.acme.finance.investor.distribution.variance;

import java.util.ArrayList;
import java.util.List;

public record DistributionReviewRequiredTitleRule(String message) implements DistributionReviewRule {
    @Override
    public List<String> check(DistributionReview item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
