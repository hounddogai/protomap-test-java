package com.acme.finance.taxops.taxreturn.audit;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DefaultTaxReturnBaselineCodePrefixRule(String prefix) implements DefaultTaxReturnBaselineRule {
    @Override
    public List<String> check(DefaultTaxReturnBaseline item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
