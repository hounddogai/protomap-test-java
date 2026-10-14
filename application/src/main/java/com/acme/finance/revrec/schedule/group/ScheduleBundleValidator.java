package com.acme.finance.revrec.schedule.group;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a schedule bundle. */
public record ScheduleBundleValidator(List<ScheduleBundleRule> rules) {
    public List<String> validate(ScheduleBundle item) {
        List<String> problems = new ArrayList<>();
        for (ScheduleBundleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduleBundle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduleBundle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduleBundle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
