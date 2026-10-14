package com.acme.finance.investor.commitment.snapshot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PendingCommitmentSnapshotCodePrefixRule(String prefix) implements PendingCommitmentSnapshotRule {
    @Override
    public List<String> check(PendingCommitmentSnapshot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
