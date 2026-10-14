package com.acme.finance.fpna.allocation.estimate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AllocationSnapshotCodePrefixRule(String prefix) implements AllocationSnapshotRule {
    @Override
    public List<String> check(AllocationSnapshot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
