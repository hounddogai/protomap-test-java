package com.acme.finance.leasing.remeasurement.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capped remeasurement schedule. */
public record CappedRemeasurementScheduleValidator(List<CappedRemeasurementScheduleRule> rules) {
    public List<String> validate(CappedRemeasurementSchedule item) {
        List<String> problems = new ArrayList<>();
        for (CappedRemeasurementScheduleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CappedRemeasurementSchedule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CappedRemeasurementSchedule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CappedRemeasurementSchedule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
