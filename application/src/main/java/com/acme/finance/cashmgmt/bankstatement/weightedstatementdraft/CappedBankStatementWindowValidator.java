package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capped bank statement window. */
public record CappedBankStatementWindowValidator(List<CappedBankStatementWindowRule> rules) {
    public List<String> validate(CappedBankStatementWindow item) {
        List<String> problems = new ArrayList<>();
        for (CappedBankStatementWindowRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CappedBankStatementWindow item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CappedBankStatementWindow> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CappedBankStatementWindow item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
