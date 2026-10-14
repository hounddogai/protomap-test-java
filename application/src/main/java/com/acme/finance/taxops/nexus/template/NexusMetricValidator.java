package com.acme.finance.taxops.nexus.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a nexus metric. */
public record NexusMetricValidator(List<NexusMetricRule> rules) {
    public List<String> validate(NexusMetric item) {
        List<String> problems = new ArrayList<>();
        for (NexusMetricRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(NexusMetric item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<NexusMetric> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (NexusMetric item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
