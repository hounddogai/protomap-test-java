package com.acme.finance.fpna.planversion.preference;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict plan version threshold. */
public record StrictPlanVersionThresholdValidator(List<StrictPlanVersionThresholdRule> rules) {
    public List<String> validate(StrictPlanVersionThreshold item) {
        List<String> problems = new ArrayList<>();
        for (StrictPlanVersionThresholdRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StrictPlanVersionThreshold item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictPlanVersionThreshold> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictPlanVersionThreshold item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
