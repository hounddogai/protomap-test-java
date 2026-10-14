package com.acme.finance.credit.rating.entry;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RatingEntryCodePrefixRule(String prefix) implements RatingEntryRule {
    @Override
    public List<String> check(RatingEntry item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
