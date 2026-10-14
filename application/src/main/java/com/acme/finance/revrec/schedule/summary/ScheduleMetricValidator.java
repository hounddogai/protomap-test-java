package com.acme.finance.revrec.schedule.summary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a schedule metric. */
public record ScheduleMetricValidator(List<ScheduleMetricRule> rules) {
    public List<String> validate(ScheduleMetric item) {
        List<String> problems = new ArrayList<>();
        for (ScheduleMetricRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduleMetric item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduleMetric> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduleMetric item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
