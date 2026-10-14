package com.acme.finance.spendctl.spendlimit.allocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SpendLimitAllocationCodePrefixRule(String prefix) implements SpendLimitAllocationRule {
    @Override
    public List<String> check(SpendLimitAllocation item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
