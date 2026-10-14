package com.acme.finance.leasing.lease.slot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a manual lease baseline. */
public record ManualLeaseBaselineValidator(List<ManualLeaseBaselineRule> rules) {
    public List<String> validate(ManualLeaseBaseline item) {
        List<String> problems = new ArrayList<>();
        for (ManualLeaseBaselineRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ManualLeaseBaseline item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ManualLeaseBaseline> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ManualLeaseBaseline item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
