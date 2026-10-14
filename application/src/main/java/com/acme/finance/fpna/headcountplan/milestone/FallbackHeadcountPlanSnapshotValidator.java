package com.acme.finance.fpna.headcountplan.milestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fallback headcount plan snapshot. */
public record FallbackHeadcountPlanSnapshotValidator(List<FallbackHeadcountPlanSnapshotRule> rules) {
    public List<String> validate(FallbackHeadcountPlanSnapshot item) {
        List<String> problems = new ArrayList<>();
        for (FallbackHeadcountPlanSnapshotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FallbackHeadcountPlanSnapshot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FallbackHeadcountPlanSnapshot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FallbackHeadcountPlanSnapshot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
