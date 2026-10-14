package com.acme.finance.investor.allocation.item;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AllocationItemCodePrefixRule(String prefix) implements AllocationItemRule {
    @Override
    public List<String> check(AllocationItem item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
