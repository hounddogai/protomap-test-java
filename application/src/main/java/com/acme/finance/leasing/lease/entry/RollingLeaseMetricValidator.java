package com.acme.finance.leasing.lease.entry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rolling lease metric. */
public record RollingLeaseMetricValidator(List<RollingLeaseMetricRule> rules) {
    public List<String> validate(RollingLeaseMetric item) {
        List<String> problems = new ArrayList<>();
        for (RollingLeaseMetricRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RollingLeaseMetric item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RollingLeaseMetric> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RollingLeaseMetric item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
