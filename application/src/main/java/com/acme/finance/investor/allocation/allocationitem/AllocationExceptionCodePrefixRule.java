package com.acme.finance.investor.allocation.allocationitem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AllocationExceptionCodePrefixRule(String prefix) implements AllocationExceptionRule {
    @Override
    public List<String> check(AllocationException item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
