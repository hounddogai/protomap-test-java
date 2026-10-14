package com.acme.finance.closeops.periodclose.budget;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a period close schedule. */
public record PeriodCloseScheduleValidator(List<PeriodCloseScheduleRule> rules) {
    public List<String> validate(PeriodCloseSchedule item) {
        List<String> problems = new ArrayList<>();
        for (PeriodCloseScheduleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PeriodCloseSchedule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PeriodCloseSchedule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PeriodCloseSchedule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
