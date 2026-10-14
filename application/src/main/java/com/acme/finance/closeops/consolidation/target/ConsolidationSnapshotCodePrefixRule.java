package com.acme.finance.closeops.consolidation.target;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ConsolidationSnapshotCodePrefixRule(String prefix) implements ConsolidationSnapshotRule {
    @Override
    public List<String> check(ConsolidationSnapshot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
