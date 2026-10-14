package com.acme.finance.cashmgmt.bankstatement.variance;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record WeightedBankStatementSnapshotCodePrefixRule(String prefix) implements WeightedBankStatementSnapshotRule {
    @Override
    public List<String> check(WeightedBankStatementSnapshot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
