package com.acme.finance.leasing.remeasurement.agreement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a remeasurement profile. */
public record RemeasurementProfileValidator(List<RemeasurementProfileRule> rules) {
    public List<String> validate(RemeasurementProfile item) {
        List<String> problems = new ArrayList<>();
        for (RemeasurementProfileRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RemeasurementProfile item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RemeasurementProfile> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RemeasurementProfile item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
