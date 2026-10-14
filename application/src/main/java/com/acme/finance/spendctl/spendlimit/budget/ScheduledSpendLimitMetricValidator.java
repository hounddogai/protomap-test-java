package com.acme.finance.spendctl.spendlimit.budget;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled spend limit metric. */
public record ScheduledSpendLimitMetricValidator(List<ScheduledSpendLimitMetricRule> rules) {
    public List<String> validate(ScheduledSpendLimitMetric item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledSpendLimitMetricRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduledSpendLimitMetric item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledSpendLimitMetric> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledSpendLimitMetric item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
