package com.acme.finance.revrec.schedule.claim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled schedule assignment. */
public record ScheduledScheduleAssignmentValidator(List<ScheduledScheduleAssignmentRule> rules) {
    public List<String> validate(ScheduledScheduleAssignment item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledScheduleAssignmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduledScheduleAssignment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledScheduleAssignment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledScheduleAssignment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
