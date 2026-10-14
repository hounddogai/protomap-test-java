package com.acme.finance.cashmgmt.bankstatement.variance;

import java.util.ArrayList;
import java.util.List;

public record WeightedBankStatementSnapshotRevisionRangeRule(
        int min,
        int max) implements WeightedBankStatementSnapshotRule {
    @Override
    public List<String> check(WeightedBankStatementSnapshot item) {
        int value = item.getRevision();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("revision %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("revision %s is above %s", value, max));
        }
        return problems;
    }
}
