package com.acme.finance.fpna.driver.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a driver estimate. */
public record DriverEstimateValidator(List<DriverEstimateRule> rules) {
    public List<String> validate(DriverEstimate item) {
        List<String> problems = new ArrayList<>();
        for (DriverEstimateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DriverEstimate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DriverEstimate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DriverEstimate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
