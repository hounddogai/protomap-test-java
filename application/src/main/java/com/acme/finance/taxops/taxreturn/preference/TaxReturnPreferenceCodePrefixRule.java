package com.acme.finance.taxops.taxreturn.preference;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TaxReturnPreferenceCodePrefixRule(String prefix) implements TaxReturnPreferenceRule {
    @Override
    public List<String> check(TaxReturnPreference item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
