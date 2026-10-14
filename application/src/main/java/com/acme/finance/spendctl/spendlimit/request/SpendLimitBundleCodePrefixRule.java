package com.acme.finance.spendctl.spendlimit.request;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SpendLimitBundleCodePrefixRule(String prefix) implements SpendLimitBundleRule {
    @Override
    public List<String> check(SpendLimitBundle item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
