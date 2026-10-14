package com.acme.finance.cashmgmt.bankstatement.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a global bank statement metric. */
public record GlobalBankStatementMetricValidator(List<GlobalBankStatementMetricRule> rules) {
    public List<String> validate(GlobalBankStatementMetric item) {
        List<String> problems = new ArrayList<>();
        for (GlobalBankStatementMetricRule rule : rules) {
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

    public void requireValid(GlobalBankStatementMetric item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<GlobalBankStatementMetric> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (GlobalBankStatementMetric item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
