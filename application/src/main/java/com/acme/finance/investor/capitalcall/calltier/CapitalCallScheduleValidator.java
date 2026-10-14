package com.acme.finance.investor.capitalcall.calltier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capital call schedule. */
public record CapitalCallScheduleValidator(List<CapitalCallScheduleRule> rules) {
    public List<String> validate(CapitalCallSchedule item) {
        List<String> problems = new ArrayList<>();
        for (CapitalCallScheduleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CapitalCallSchedule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CapitalCallSchedule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CapitalCallSchedule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
