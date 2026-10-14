package com.acme.finance.leasing.lease.leaseplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted lease rule. */
public record WeightedLeaseRuleValidator(List<WeightedLeaseRuleRule> rules) {
    public List<String> validate(WeightedLeaseRule item) {
        List<String> problems = new ArrayList<>();
        for (WeightedLeaseRuleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedLeaseRule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedLeaseRule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedLeaseRule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
