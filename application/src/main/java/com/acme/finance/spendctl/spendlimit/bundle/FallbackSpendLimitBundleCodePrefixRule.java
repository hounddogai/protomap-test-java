package com.acme.finance.spendctl.spendlimit.bundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FallbackSpendLimitBundleCodePrefixRule(String prefix) implements FallbackSpendLimitBundleRule {
    @Override
    public List<String> check(FallbackSpendLimitBundle item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
