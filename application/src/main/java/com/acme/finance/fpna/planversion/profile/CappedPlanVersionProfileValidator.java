package com.acme.finance.fpna.planversion.profile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capped plan version profile. */
public record CappedPlanVersionProfileValidator(List<CappedPlanVersionProfileRule> rules) {
    public List<String> validate(CappedPlanVersionProfile item) {
        List<String> problems = new ArrayList<>();
        for (CappedPlanVersionProfileRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CappedPlanVersionProfile item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CappedPlanVersionProfile> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CappedPlanVersionProfile item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
