package com.acme.finance.leasing.lease.baseline;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a global lease milestone. */
public record GlobalLeaseMilestoneValidator(List<GlobalLeaseMilestoneRule> rules) {
    public List<String> validate(GlobalLeaseMilestone item) {
        List<String> problems = new ArrayList<>();
        for (GlobalLeaseMilestoneRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(GlobalLeaseMilestone item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<GlobalLeaseMilestone> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (GlobalLeaseMilestone item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
