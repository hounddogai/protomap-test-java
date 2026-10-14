package com.acme.finance.cashmgmt.sweep.manifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lenient sweep assignment. */
public record LenientSweepAssignmentValidator(List<LenientSweepAssignmentRule> rules) {
    public List<String> validate(LenientSweepAssignment item) {
        List<String> problems = new ArrayList<>();
        for (LenientSweepAssignmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LenientSweepAssignment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LenientSweepAssignment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LenientSweepAssignment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
