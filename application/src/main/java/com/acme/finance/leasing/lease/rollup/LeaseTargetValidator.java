package com.acme.finance.leasing.lease.rollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lease target. */
public record LeaseTargetValidator(List<LeaseTargetRule> rules) {
    public List<String> validate(LeaseTarget item) {
        List<String> problems = new ArrayList<>();
        for (LeaseTargetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LeaseTarget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LeaseTarget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LeaseTarget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
