package com.acme.finance.taxops.provision.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending provision metric. */
public record PendingProvisionMetricValidator(List<PendingProvisionMetricRule> rules) {
    public List<String> validate(PendingProvisionMetric item) {
        List<String> problems = new ArrayList<>();
        for (PendingProvisionMetricRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PendingProvisionMetric item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingProvisionMetric> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingProvisionMetric item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
