package com.acme.finance.leasing.renewal.schedule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a renewal schedule. */
public record RenewalScheduleValidator(List<RenewalScheduleRule> rules) {
    public List<String> validate(RenewalSchedule item) {
        List<String> problems = new ArrayList<>();
        for (RenewalScheduleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RenewalSchedule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RenewalSchedule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RenewalSchedule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
