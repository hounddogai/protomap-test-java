package com.acme.finance.investor.allocation.entry;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AllocationEntryCodePrefixRule(String prefix) implements AllocationEntryRule {
    @Override
    public List<String> check(AllocationEntry item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
