package com.acme.finance.cashmgmt.bankstatement.variance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a bank statement tier. */
public record BankStatementTierValidator(List<BankStatementTierRule> rules) {
    public List<String> validate(BankStatementTier item) {
        List<String> problems = new ArrayList<>();
        for (BankStatementTierRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BankStatementTier item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BankStatementTier> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BankStatementTier item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
