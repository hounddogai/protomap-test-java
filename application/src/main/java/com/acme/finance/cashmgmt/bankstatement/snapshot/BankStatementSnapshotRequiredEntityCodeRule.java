package com.acme.finance.cashmgmt.bankstatement.snapshot;

import java.util.ArrayList;
import java.util.List;

public record BankStatementSnapshotRequiredEntityCodeRule(String message) implements BankStatementSnapshotRule {
    @Override
    public List<String> check(BankStatementSnapshot item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
