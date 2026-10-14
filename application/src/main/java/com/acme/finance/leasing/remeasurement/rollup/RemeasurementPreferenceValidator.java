package com.acme.finance.leasing.remeasurement.rollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a remeasurement preference. */
public record RemeasurementPreferenceValidator(List<RemeasurementPreferenceRule> rules) {
    public List<String> validate(RemeasurementPreference item) {
        List<String> problems = new ArrayList<>();
        for (RemeasurementPreferenceRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RemeasurementPreference item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RemeasurementPreference> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RemeasurementPreference item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
