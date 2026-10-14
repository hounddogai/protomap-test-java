package com.acme.finance.leasing.renewal.renewalschedule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict renewal schedule. */
public record StrictRenewalScheduleValidator(List<StrictRenewalScheduleRule> rules) {
    public List<String> validate(StrictRenewalSchedule item) {
        List<String> problems = new ArrayList<>();
        for (StrictRenewalScheduleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StrictRenewalSchedule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictRenewalSchedule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictRenewalSchedule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
