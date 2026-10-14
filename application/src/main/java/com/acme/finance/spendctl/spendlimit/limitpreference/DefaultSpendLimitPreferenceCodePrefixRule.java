package com.acme.finance.spendctl.spendlimit.limitpreference;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DefaultSpendLimitPreferenceCodePrefixRule(String prefix) implements DefaultSpendLimitPreferenceRule {
    @Override
    public List<String> check(DefaultSpendLimitPreference item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
