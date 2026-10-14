package com.acme.finance.closeops.reconciliation.estimate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record BatchedReconciliationSnapshotCodePrefixRule(String prefix) implements BatchedReconciliationSnapshotRule {
    @Override
    public List<String> check(BatchedReconciliationSnapshot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
