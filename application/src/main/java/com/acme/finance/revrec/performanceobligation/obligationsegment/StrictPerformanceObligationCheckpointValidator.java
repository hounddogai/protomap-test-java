package com.acme.finance.revrec.performanceobligation.obligationsegment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict performance obligation checkpoint. */
public record StrictPerformanceObligationCheckpointValidator(List<StrictPerformanceObligationCheckpointRule> rules) {
    public List<String> validate(StrictPerformanceObligationCheckpoint item) {
        List<String> problems = new ArrayList<>();
        for (StrictPerformanceObligationCheckpointRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StrictPerformanceObligationCheckpoint item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictPerformanceObligationCheckpoint> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictPerformanceObligationCheckpoint item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
