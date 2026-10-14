package com.acme.finance.closeops.periodclose.digest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled period close allocation. */
public record ScheduledPeriodCloseAllocationValidator(List<ScheduledPeriodCloseAllocationRule> rules) {
    public List<String> validate(ScheduledPeriodCloseAllocation item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledPeriodCloseAllocationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduledPeriodCloseAllocation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledPeriodCloseAllocation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledPeriodCloseAllocation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
