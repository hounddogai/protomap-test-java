package com.acme.finance.leasing.remeasurement.score;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a remeasurement score. */
public record RemeasurementScoreValidator(List<RemeasurementScoreRule> rules) {
    public List<String> validate(RemeasurementScore item) {
        List<String> problems = new ArrayList<>();
        for (RemeasurementScoreRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RemeasurementScore item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RemeasurementScore> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RemeasurementScore item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
