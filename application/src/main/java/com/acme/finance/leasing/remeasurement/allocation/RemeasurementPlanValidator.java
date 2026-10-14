package com.acme.finance.leasing.remeasurement.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a remeasurement plan. */
public record RemeasurementPlanValidator(List<RemeasurementPlanRule> rules) {
    public List<String> validate(RemeasurementPlan item) {
        List<String> problems = new ArrayList<>();
        for (RemeasurementPlanRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RemeasurementPlan item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RemeasurementPlan> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RemeasurementPlan item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
