package com.acme.finance.taxops.taxreturn.review;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TaxReturnMappingCodePrefixRule(String prefix) implements TaxReturnMappingRule {
    @Override
    public List<String> check(TaxReturnMapping item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
