package com.acme.finance.investor.fund.preference;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FallbackFundPreferenceCodePrefixRule(String prefix) implements FallbackFundPreferenceRule {
    @Override
    public List<String> check(FallbackFundPreference item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
