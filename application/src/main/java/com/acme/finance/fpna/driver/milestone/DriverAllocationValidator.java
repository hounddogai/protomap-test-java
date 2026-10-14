package com.acme.finance.fpna.driver.milestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a driver allocation. */
public record DriverAllocationValidator(List<DriverAllocationRule> rules) {
    public List<String> validate(DriverAllocation item) {
        List<String> problems = new ArrayList<>();
        for (DriverAllocationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DriverAllocation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DriverAllocation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DriverAllocation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
