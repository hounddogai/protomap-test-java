package com.acme.finance.investor.allocation.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AllocationTierCodePrefixRule(String prefix) implements AllocationTierRule {
    @Override
    public List<String> check(AllocationTier item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
