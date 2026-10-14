package com.acme.finance.cashmgmt.bankstatement.rollup;

import java.util.ArrayList;
import java.util.List;

public record BankStatementRollupCreatedAtRangeRule(int min, int max) implements BankStatementRollupRule {
    @Override
    public List<String> check(BankStatementRollup item) {
        int value = item.getCreatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("created at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
