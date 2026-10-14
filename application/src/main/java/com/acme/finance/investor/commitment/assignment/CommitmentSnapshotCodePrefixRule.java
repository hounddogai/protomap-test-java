package com.acme.finance.investor.commitment.assignment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CommitmentSnapshotCodePrefixRule(String prefix) implements CommitmentSnapshotRule {
    @Override
    public List<String> check(CommitmentSnapshot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
