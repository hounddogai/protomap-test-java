package com.acme.finance.fpna.planversion.reservation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a plan version segment. */
public record PlanVersionSegmentValidator(List<PlanVersionSegmentRule> rules) {
    public List<String> validate(PlanVersionSegment item) {
        List<String> problems = new ArrayList<>();
        for (PlanVersionSegmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PlanVersionSegment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PlanVersionSegment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PlanVersionSegment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
