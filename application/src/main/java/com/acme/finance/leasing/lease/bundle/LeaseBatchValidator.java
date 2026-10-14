package com.acme.finance.leasing.lease.bundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lease batch. */
public record LeaseBatchValidator(List<LeaseBatchRule> rules) {
    public List<String> validate(LeaseBatch item) {
        List<String> problems = new ArrayList<>();
        for (LeaseBatchRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LeaseBatch item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LeaseBatch> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LeaseBatch item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
