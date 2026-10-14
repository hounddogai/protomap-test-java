package com.acme.finance.taxops.provision.threshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a provision metric. */
public record ProvisionMetricValidator(List<ProvisionMetricRule> rules) {
    public List<String> validate(ProvisionMetric item) {
        List<String> problems = new ArrayList<>();
        for (ProvisionMetricRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ProvisionMetric item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ProvisionMetric> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ProvisionMetric item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
