package com.acme.finance.fpna.headcountplan.target;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled headcount plan metric. */
public record ScheduledHeadcountPlanMetricValidator(List<ScheduledHeadcountPlanMetricRule> rules) {
    public List<String> validate(ScheduledHeadcountPlanMetric item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledHeadcountPlanMetricRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduledHeadcountPlanMetric item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledHeadcountPlanMetric> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledHeadcountPlanMetric item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
