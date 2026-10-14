package com.acme.finance.taxops.nexus.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lenient nexus metric. */
public record LenientNexusMetricValidator(List<LenientNexusMetricRule> rules) {
    public List<String> validate(LenientNexusMetric item) {
        List<String> problems = new ArrayList<>();
        for (LenientNexusMetricRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(LenientNexusMetric item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LenientNexusMetric> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LenientNexusMetric item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
