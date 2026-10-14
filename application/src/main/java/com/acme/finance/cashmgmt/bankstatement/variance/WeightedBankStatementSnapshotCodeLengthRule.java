package com.acme.finance.cashmgmt.bankstatement.variance;

import java.util.ArrayList;
import java.util.List;

public record WeightedBankStatementSnapshotCodeLengthRule(int maxLength) implements WeightedBankStatementSnapshotRule {
    @Override
    public List<String> check(WeightedBankStatementSnapshot item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
