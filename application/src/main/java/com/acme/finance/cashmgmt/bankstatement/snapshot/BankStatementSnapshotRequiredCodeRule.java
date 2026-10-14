package com.acme.finance.cashmgmt.bankstatement.snapshot;

import java.util.ArrayList;
import java.util.List;

public record BankStatementSnapshotRequiredCodeRule(String message) implements BankStatementSnapshotRule {
    @Override
    public List<String> check(BankStatementSnapshot item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
