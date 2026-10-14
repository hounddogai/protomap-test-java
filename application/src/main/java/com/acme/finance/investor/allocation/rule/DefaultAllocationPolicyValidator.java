package com.acme.finance.investor.allocation.rule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a default allocation policy. */
public record DefaultAllocationPolicyValidator(List<DefaultAllocationPolicyRule> rules) {
    public List<String> validate(DefaultAllocationPolicy item) {
        List<String> problems = new ArrayList<>();
        for (DefaultAllocationPolicyRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DefaultAllocationPolicy item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DefaultAllocationPolicy> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DefaultAllocationPolicy item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
