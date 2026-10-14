package com.acme.finance.investor.nav.proposal;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record WeightedNavEntryCodePrefixRule(String prefix) implements WeightedNavEntryRule {
    @Override
    public List<String> check(WeightedNavEntry item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
