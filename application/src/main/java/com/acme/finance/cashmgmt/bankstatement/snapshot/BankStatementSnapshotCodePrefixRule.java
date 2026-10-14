package com.acme.finance.cashmgmt.bankstatement.snapshot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record BankStatementSnapshotCodePrefixRule(String prefix) implements BankStatementSnapshotRule {
    @Override
    public List<String> check(BankStatementSnapshot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
