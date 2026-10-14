package com.acme.finance.taxops.taxreturn.summary;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TaxReturnBaselineCodePrefixRule(String prefix) implements TaxReturnBaselineRule {
    @Override
    public List<String> check(TaxReturnBaseline item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
