package com.acme.finance.leasing.renewal.summary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched renewal schedule. */
public record BatchedRenewalScheduleValidator(List<BatchedRenewalScheduleRule> rules) {
    public List<String> validate(BatchedRenewalSchedule item) {
        List<String> problems = new ArrayList<>();
        for (BatchedRenewalScheduleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BatchedRenewalSchedule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedRenewalSchedule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedRenewalSchedule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
