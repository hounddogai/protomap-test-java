package com.acme.finance.leasing.remeasurement.policy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a remeasurement policy. */
public record RemeasurementPolicyValidator(List<RemeasurementPolicyRule> rules) {
    public List<String> validate(RemeasurementPolicy item) {
        List<String> problems = new ArrayList<>();
        for (RemeasurementPolicyRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RemeasurementPolicy item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RemeasurementPolicy> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RemeasurementPolicy item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
