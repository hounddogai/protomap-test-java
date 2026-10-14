package com.acme.finance.fpna.allocation.policy;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AllocationAdjustmentCodePrefixRule(String prefix) implements AllocationAdjustmentRule {
    @Override
    public List<String> check(AllocationAdjustment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
