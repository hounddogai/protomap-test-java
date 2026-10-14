package com.acme.finance.revrec.schedule.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a schedule allocation. */
public record ScheduleAllocationValidator(List<ScheduleAllocationRule> rules) {
    public List<String> validate(ScheduleAllocation item) {
        List<String> problems = new ArrayList<>();
        for (ScheduleAllocationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduleAllocation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduleAllocation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduleAllocation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
