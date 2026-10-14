package com.acme.finance.revrec.schedule.group;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a schedule group. */
public record ScheduleGroupValidator(List<ScheduleGroupRule> rules) {
    public List<String> validate(ScheduleGroup item) {
        List<String> problems = new ArrayList<>();
        for (ScheduleGroupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduleGroup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduleGroup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduleGroup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
