package com.acme.finance.fpna.planversion.baseline;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled plan version request. */
public record ScheduledPlanVersionRequestValidator(List<ScheduledPlanVersionRequestRule> rules) {
    public List<String> validate(ScheduledPlanVersionRequest item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledPlanVersionRequestRule rule : rules) {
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

    public void requireValid(ScheduledPlanVersionRequest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledPlanVersionRequest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledPlanVersionRequest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
