package com.acme.finance.cashmgmt.bankstatement.variance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted bank statement snapshot. */
public record WeightedBankStatementSnapshotValidator(List<WeightedBankStatementSnapshotRule> rules) {
    public List<String> validate(WeightedBankStatementSnapshot item) {
        List<String> problems = new ArrayList<>();
        for (WeightedBankStatementSnapshotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedBankStatementSnapshot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedBankStatementSnapshot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedBankStatementSnapshot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
