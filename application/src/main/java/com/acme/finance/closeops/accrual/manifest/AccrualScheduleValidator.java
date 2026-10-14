package com.acme.finance.closeops.accrual.manifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a accrual schedule. */
public record AccrualScheduleValidator(List<AccrualScheduleRule> rules) {
    public List<String> validate(AccrualSchedule item) {
        List<String> problems = new ArrayList<>();
        for (AccrualScheduleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AccrualSchedule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AccrualSchedule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AccrualSchedule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
