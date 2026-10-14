package com.acme.finance.investor.allocation.allocationadjustment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AllocationGroupCodePrefixRule(String prefix) implements AllocationGroupRule {
    @Override
    public List<String> check(AllocationGroup item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
