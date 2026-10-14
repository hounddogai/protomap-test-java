package com.acme.finance.leasing.remeasurement.summary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending remeasurement rollup. */
public record PendingRemeasurementRollupValidator(List<PendingRemeasurementRollupRule> rules) {
    public List<String> validate(PendingRemeasurementRollup item) {
        List<String> problems = new ArrayList<>();
        for (PendingRemeasurementRollupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PendingRemeasurementRollup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingRemeasurementRollup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingRemeasurementRollup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
