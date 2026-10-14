package com.acme.finance.fpna.driver.summary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a primary driver schedule. */
public record PrimaryDriverScheduleValidator(List<PrimaryDriverScheduleRule> rules) {
    public List<String> validate(PrimaryDriverSchedule item) {
        List<String> problems = new ArrayList<>();
        for (PrimaryDriverScheduleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PrimaryDriverSchedule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PrimaryDriverSchedule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PrimaryDriverSchedule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
