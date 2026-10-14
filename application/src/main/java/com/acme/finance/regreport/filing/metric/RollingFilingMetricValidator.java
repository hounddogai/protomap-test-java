package com.acme.finance.regreport.filing.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rolling filing metric. */
public record RollingFilingMetricValidator(List<RollingFilingMetricRule> rules) {
    public List<String> validate(RollingFilingMetric item) {
        List<String> problems = new ArrayList<>();
        for (RollingFilingMetricRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RollingFilingMetric item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RollingFilingMetric> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RollingFilingMetric item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
