package com.acme.finance.revrec.schedule.agreement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a schedule assignment. */
public record ScheduleAssignmentValidator(List<ScheduleAssignmentRule> rules) {
    public List<String> validate(ScheduleAssignment item) {
        List<String> problems = new ArrayList<>();
        for (ScheduleAssignmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduleAssignment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduleAssignment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduleAssignment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
