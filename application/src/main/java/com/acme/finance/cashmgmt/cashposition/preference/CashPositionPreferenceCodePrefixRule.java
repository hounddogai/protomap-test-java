package com.acme.finance.cashmgmt.cashposition.preference;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CashPositionPreferenceCodePrefixRule(String prefix) implements CashPositionPreferenceRule {
    @Override
    public List<String> check(CashPositionPreference item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
