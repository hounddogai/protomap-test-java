package com.acme.finance.leasing.rightofuse.assignment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a right of use metric. */
public record RightOfUseMetricValidator(List<RightOfUseMetricRule> rules) {
    public List<String> validate(RightOfUseMetric item) {
        List<String> problems = new ArrayList<>();
        for (RightOfUseMetricRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RightOfUseMetric item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RightOfUseMetric> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RightOfUseMetric item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
