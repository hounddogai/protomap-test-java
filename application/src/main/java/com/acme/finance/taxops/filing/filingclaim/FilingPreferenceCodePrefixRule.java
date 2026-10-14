package com.acme.finance.taxops.filing.filingclaim;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FilingPreferenceCodePrefixRule(String prefix) implements FilingPreferenceRule {
    @Override
    public List<String> check(FilingPreference item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
