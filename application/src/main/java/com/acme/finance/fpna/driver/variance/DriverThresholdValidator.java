package com.acme.finance.fpna.driver.variance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a driver threshold. */
public record DriverThresholdValidator(List<DriverThresholdRule> rules) {
    public List<String> validate(DriverThreshold item) {
        List<String> problems = new ArrayList<>();
        for (DriverThresholdRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DriverThreshold item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DriverThreshold> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DriverThreshold item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
