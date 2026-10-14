package com.acme.finance.credit.rating.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PendingRatingMetricCodePrefixRule(String prefix) implements PendingRatingMetricRule {
    @Override
    public List<String> check(PendingRatingMetric item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
