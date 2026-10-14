package com.acme.finance.cashmgmt.sweep.target;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a global sweep assignment. */
public record GlobalSweepAssignmentValidator(List<GlobalSweepAssignmentRule> rules) {
    public List<String> validate(GlobalSweepAssignment item) {
        List<String> problems = new ArrayList<>();
        for (GlobalSweepAssignmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(GlobalSweepAssignment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<GlobalSweepAssignment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (GlobalSweepAssignment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
