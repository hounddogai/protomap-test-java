package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rolling remeasurement summary. */
public record RollingRemeasurementSummaryValidator(List<RollingRemeasurementSummaryRule> rules) {
    public List<String> validate(RollingRemeasurementSummary item) {
        List<String> problems = new ArrayList<>();
        for (RollingRemeasurementSummaryRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RollingRemeasurementSummary item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RollingRemeasurementSummary> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RollingRemeasurementSummary item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
