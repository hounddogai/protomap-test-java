package com.acme.finance.cashmgmt.bankstatement.snapshot;

import java.util.ArrayList;
import java.util.List;

public record BankStatementSnapshotExpiresAtRangeRule(int min, int max) implements BankStatementSnapshotRule {
    @Override
    public List<String> check(BankStatementSnapshot item) {
        int value = item.getExpiresAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("expires at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
