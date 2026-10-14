package com.acme.finance.cashmgmt.bankstatement.entry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a bank statement policy. */
public record BankStatementPolicyValidator(List<BankStatementPolicyRule> rules) {
    public List<String> validate(BankStatementPolicy item) {
        List<String> problems = new ArrayList<>();
        for (BankStatementPolicyRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BankStatementPolicy item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BankStatementPolicy> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BankStatementPolicy item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
