package com.acme.finance.investor.distribution.review;

import java.util.ArrayList;
import java.util.List;

public record StrictDistributionReviewLabelLengthRule(int maxLength) implements StrictDistributionReviewRule {
    @Override
    public List<String> check(StrictDistributionReview item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
