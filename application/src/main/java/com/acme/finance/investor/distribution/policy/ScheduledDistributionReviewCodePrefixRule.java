package com.acme.finance.investor.distribution.policy;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScheduledDistributionReviewCodePrefixRule(String prefix) implements ScheduledDistributionReviewRule {
    @Override
    public List<String> check(ScheduledDistributionReview item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
