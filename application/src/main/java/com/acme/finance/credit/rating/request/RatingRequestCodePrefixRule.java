package com.acme.finance.credit.rating.request;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RatingRequestCodePrefixRule(String prefix) implements RatingRequestRule {
    @Override
    public List<String> check(RatingRequest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
