package com.acme.finance.fpna.driver.rule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a driver bundle. */
public record DriverBundleValidator(List<DriverBundleRule> rules) {
    public List<String> validate(DriverBundle item) {
        List<String> problems = new ArrayList<>();
        for (DriverBundleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DriverBundle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DriverBundle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DriverBundle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
