package com.acme.finance.investor.allocation.allocationassignment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record GlobalAllocationEntryCodePrefixRule(String prefix) implements GlobalAllocationEntryRule {
    @Override
    public List<String> check(GlobalAllocationEntry item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
