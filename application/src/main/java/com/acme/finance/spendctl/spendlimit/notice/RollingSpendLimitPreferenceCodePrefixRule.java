package com.acme.finance.spendctl.spendlimit.notice;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RollingSpendLimitPreferenceCodePrefixRule(String prefix) implements RollingSpendLimitPreferenceRule {
    @Override
    public List<String> check(RollingSpendLimitPreference item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
