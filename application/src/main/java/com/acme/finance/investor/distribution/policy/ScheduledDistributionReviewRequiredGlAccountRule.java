package com.acme.finance.investor.distribution.policy;

import java.util.ArrayList;
import java.util.List;

public record ScheduledDistributionReviewRequiredGlAccountRule(
        String message) implements ScheduledDistributionReviewRule {
    @Override
    public List<String> check(ScheduledDistributionReview item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
