package com.acme.finance.leasing.lease.preference;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lease rule. */
public record LeaseRuleValidator(List<LeaseRuleRule> rules) {
    public List<String> validate(LeaseRule item) {
        List<String> problems = new ArrayList<>();
        for (LeaseRuleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LeaseRule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LeaseRule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LeaseRule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
