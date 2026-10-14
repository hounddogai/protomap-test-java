package com.acme.finance.investor.distribution.policy;

import java.util.ArrayList;
import java.util.List;

public record ScheduledDistributionReviewNameLengthRule(int maxLength) implements ScheduledDistributionReviewRule {
    @Override
    public List<String> check(ScheduledDistributionReview item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
