package com.acme.finance.credit.rating.quota;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RatingBaselineCodePrefixRule(String prefix) implements RatingBaselineRule {
    @Override
    public List<String> check(RatingBaseline item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
