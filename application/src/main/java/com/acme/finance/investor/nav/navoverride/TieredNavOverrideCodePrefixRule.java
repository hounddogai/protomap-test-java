package com.acme.finance.investor.nav.navoverride;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TieredNavOverrideCodePrefixRule(String prefix) implements TieredNavOverrideRule {
    @Override
    public List<String> check(TieredNavOverride item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
