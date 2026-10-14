package com.acme.finance.cashmgmt.bankstatement.overrideitem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a bank statement override. */
public record BankStatementOverrideValidator(List<BankStatementOverrideRule> rules) {
    public List<String> validate(BankStatementOverride item) {
        List<String> problems = new ArrayList<>();
        for (BankStatementOverrideRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(BankStatementOverride item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BankStatementOverride> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BankStatementOverride item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
