package com.acme.finance.investor.allocation.snapshot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LegacyAllocationSnapshotCodePrefixRule(String prefix) implements LegacyAllocationSnapshotRule {
    @Override
    public List<String> check(LegacyAllocationSnapshot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
