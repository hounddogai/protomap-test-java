package com.acme.finance.taxops.taxreturn.preference;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TaxReturnScoreCodePrefixRule(String prefix) implements TaxReturnScoreRule {
    @Override
    public List<String> check(TaxReturnScore item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
