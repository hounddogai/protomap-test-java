package com.acme.finance.investor.allocation.profile;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AllocationPolicyCodePrefixRule(String prefix) implements AllocationPolicyRule {
    @Override
    public List<String> check(AllocationPolicy item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
