package com.acme.finance.credit.rating.agreement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PendingRatingRequestCodePrefixRule(String prefix) implements PendingRatingRequestRule {
    @Override
    public List<String> check(PendingRatingRequest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
