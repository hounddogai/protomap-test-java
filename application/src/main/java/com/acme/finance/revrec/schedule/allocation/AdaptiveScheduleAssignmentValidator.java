package com.acme.finance.revrec.schedule.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive schedule assignment. */
public record AdaptiveScheduleAssignmentValidator(List<AdaptiveScheduleAssignmentRule> rules) {
    public List<String> validate(AdaptiveScheduleAssignment item) {
        List<String> problems = new ArrayList<>();
        for (AdaptiveScheduleAssignmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AdaptiveScheduleAssignment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptiveScheduleAssignment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptiveScheduleAssignment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
