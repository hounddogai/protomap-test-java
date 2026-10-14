package com.acme.finance.credit.rating.overrideitem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RatingLedgerCodePrefixRule(String prefix) implements RatingLedgerRule {
    @Override
    public List<String> check(RatingLedger item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
