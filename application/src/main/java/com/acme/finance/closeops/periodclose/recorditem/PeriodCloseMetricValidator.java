package com.acme.finance.closeops.periodclose.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a period close metric. */
public record PeriodCloseMetricValidator(List<PeriodCloseMetricRule> rules) {
    public List<String> validate(PeriodCloseMetric item) {
        List<String> problems = new ArrayList<>();
        for (PeriodCloseMetricRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PeriodCloseMetric item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PeriodCloseMetric> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PeriodCloseMetric item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
