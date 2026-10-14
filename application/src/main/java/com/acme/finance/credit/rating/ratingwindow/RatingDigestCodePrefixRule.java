package com.acme.finance.credit.rating.ratingwindow;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RatingDigestCodePrefixRule(String prefix) implements RatingDigestRule {
    @Override
    public List<String> check(RatingDigest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
