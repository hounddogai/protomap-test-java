package com.acme.finance.fpna.allocation.allocationslot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FallbackAllocationOverrideCodePrefixRule(String prefix) implements FallbackAllocationOverrideRule {
    @Override
    public List<String> check(FallbackAllocationOverride item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
