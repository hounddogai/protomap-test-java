package com.acme.finance.cashmgmt.bankstatement.entry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a bank statement score. */
public record BankStatementScoreValidator(List<BankStatementScoreRule> rules) {
    public List<String> validate(BankStatementScore item) {
        List<String> problems = new ArrayList<>();
        for (BankStatementScoreRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BankStatementScore item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BankStatementScore> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BankStatementScore item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
