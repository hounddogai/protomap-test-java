package com.acme.finance.cashmgmt.bankstatement.draft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a bank statement estimate. */
public record BankStatementEstimateValidator(List<BankStatementEstimateRule> rules) {
    public List<String> validate(BankStatementEstimate item) {
        List<String> problems = new ArrayList<>();
        for (BankStatementEstimateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BankStatementEstimate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BankStatementEstimate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BankStatementEstimate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
