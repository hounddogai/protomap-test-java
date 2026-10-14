package com.acme.finance.investor.allocation.cycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a regional allocation metric. */
public record RegionalAllocationMetricValidator(List<RegionalAllocationMetricRule> rules) {
    public List<String> validate(RegionalAllocationMetric item) {
        List<String> problems = new ArrayList<>();
        for (RegionalAllocationMetricRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RegionalAllocationMetric item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RegionalAllocationMetric> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RegionalAllocationMetric item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
