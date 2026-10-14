package com.acme.finance.regreport.statutoryreturn.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a statutory return metric. */
public record StatutoryReturnMetricValidator(List<StatutoryReturnMetricRule> rules) {
    public List<String> validate(StatutoryReturnMetric item) {
        List<String> problems = new ArrayList<>();
        for (StatutoryReturnMetricRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StatutoryReturnMetric item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StatutoryReturnMetric> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StatutoryReturnMetric item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
