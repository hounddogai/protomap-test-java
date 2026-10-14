package com.acme.finance.investor.nav.navcheckpoint;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched nav group. */
public record BatchedNavGroupValidator(List<BatchedNavGroupRule> rules) {
    public List<String> validate(BatchedNavGroup item) {
        List<String> problems = new ArrayList<>();
        for (BatchedNavGroupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BatchedNavGroup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedNavGroup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedNavGroup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
