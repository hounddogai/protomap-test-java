package com.acme.finance.taxops.taxreturn.assignment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LegacyTaxReturnWindowCodePrefixRule(String prefix) implements LegacyTaxReturnWindowRule {
    @Override
    public List<String> check(LegacyTaxReturnWindow item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
