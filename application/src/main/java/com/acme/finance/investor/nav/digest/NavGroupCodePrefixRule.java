package com.acme.finance.investor.nav.digest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record NavGroupCodePrefixRule(String prefix) implements NavGroupRule {
    @Override
    public List<String> check(NavGroup item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
