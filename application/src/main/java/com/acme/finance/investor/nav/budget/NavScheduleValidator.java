package com.acme.finance.investor.nav.budget;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a nav schedule. */
public record NavScheduleValidator(List<NavScheduleRule> rules) {
    public List<String> validate(NavSchedule item) {
        List<String> problems = new ArrayList<>();
        for (NavScheduleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(NavSchedule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<NavSchedule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (NavSchedule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
