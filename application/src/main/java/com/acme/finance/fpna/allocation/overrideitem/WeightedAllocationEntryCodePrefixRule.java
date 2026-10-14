package com.acme.finance.fpna.allocation.overrideitem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record WeightedAllocationEntryCodePrefixRule(String prefix) implements WeightedAllocationEntryRule {
    @Override
    public List<String> check(WeightedAllocationEntry item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
