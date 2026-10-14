package com.acme.finance.credit.rating.batch;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RatingMetricCodePrefixRule(String prefix) implements RatingMetricRule {
    @Override
    public List<String> check(RatingMetric item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
