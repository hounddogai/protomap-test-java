package com.acme.finance.investor.nav.rule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record StrictNavPolicyCodePrefixRule(String prefix) implements StrictNavPolicyRule {
    @Override
    public List<String> check(StrictNavPolicy item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
