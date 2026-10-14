package com.acme.finance.closeops.periodclose.allocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record WeightedPeriodCloseAllocationCodePrefixRule(String prefix) implements WeightedPeriodCloseAllocationRule {
    @Override
    public List<String> check(WeightedPeriodCloseAllocation item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
