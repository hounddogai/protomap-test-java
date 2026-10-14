package com.acme.finance.investor.allocation.claim;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CappedAllocationSnapshotCodePrefixRule(String prefix) implements CappedAllocationSnapshotRule {
    @Override
    public List<String> check(CappedAllocationSnapshot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
