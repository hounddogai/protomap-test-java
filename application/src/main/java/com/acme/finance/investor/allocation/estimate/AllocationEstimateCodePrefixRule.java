package com.acme.finance.investor.allocation.estimate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AllocationEstimateCodePrefixRule(String prefix) implements AllocationEstimateRule {
    @Override
    public List<String> check(AllocationEstimate item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
