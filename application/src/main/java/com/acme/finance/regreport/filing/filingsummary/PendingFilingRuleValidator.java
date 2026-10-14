package com.acme.finance.regreport.filing.filingsummary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending filing rule. */
public record PendingFilingRuleValidator(List<PendingFilingRuleRule> rules) {
    public List<String> validate(PendingFilingRule item) {
        List<String> problems = new ArrayList<>();
        for (PendingFilingRuleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PendingFilingRule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingFilingRule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingFilingRule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
