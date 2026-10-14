package com.acme.finance.cashmgmt.pool.manifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a global pool assignment. */
public record GlobalPoolAssignmentValidator(List<GlobalPoolAssignmentRule> rules) {
    public List<String> validate(GlobalPoolAssignment item) {
        List<String> problems = new ArrayList<>();
        for (GlobalPoolAssignmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(GlobalPoolAssignment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<GlobalPoolAssignment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (GlobalPoolAssignment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
