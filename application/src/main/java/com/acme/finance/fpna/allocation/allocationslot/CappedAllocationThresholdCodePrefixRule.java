package com.acme.finance.fpna.allocation.allocationslot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CappedAllocationThresholdCodePrefixRule(String prefix) implements CappedAllocationThresholdRule {
    @Override
    public List<String> check(CappedAllocationThreshold item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
