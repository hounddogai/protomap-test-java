package com.acme.finance.leasing.lease.baseline;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a global lease schedule. */
public record GlobalLeaseScheduleValidator(List<GlobalLeaseScheduleRule> rules) {
    public List<String> validate(GlobalLeaseSchedule item) {
        List<String> problems = new ArrayList<>();
        for (GlobalLeaseScheduleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(GlobalLeaseSchedule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<GlobalLeaseSchedule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (GlobalLeaseSchedule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
