package com.acme.finance.investor.allocation.variance;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AllocationCycleCodePrefixRule(String prefix) implements AllocationCycleRule {
    @Override
    public List<String> check(AllocationCycle item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
