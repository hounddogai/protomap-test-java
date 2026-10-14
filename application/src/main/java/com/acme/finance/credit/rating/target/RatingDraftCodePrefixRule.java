package com.acme.finance.credit.rating.target;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RatingDraftCodePrefixRule(String prefix) implements RatingDraftRule {
    @Override
    public List<String> check(RatingDraft item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
