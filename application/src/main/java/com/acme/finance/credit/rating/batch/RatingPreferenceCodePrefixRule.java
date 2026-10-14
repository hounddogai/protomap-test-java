package com.acme.finance.credit.rating.batch;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RatingPreferenceCodePrefixRule(String prefix) implements RatingPreferenceRule {
    @Override
    public List<String> check(RatingPreference item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
