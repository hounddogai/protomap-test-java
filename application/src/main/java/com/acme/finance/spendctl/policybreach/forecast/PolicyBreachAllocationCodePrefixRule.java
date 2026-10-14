package com.acme.finance.spendctl.policybreach.forecast;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PolicyBreachAllocationCodePrefixRule(String prefix) implements PolicyBreachAllocationRule {
    @Override
    public List<String> check(PolicyBreachAllocation item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
