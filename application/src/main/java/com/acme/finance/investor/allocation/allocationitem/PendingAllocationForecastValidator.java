package com.acme.finance.investor.allocation.allocationitem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending allocation forecast. */
public record PendingAllocationForecastValidator(List<PendingAllocationForecastRule> rules) {
    public List<String> validate(PendingAllocationForecast item) {
        List<String> problems = new ArrayList<>();
        for (PendingAllocationForecastRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PendingAllocationForecast item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingAllocationForecast> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingAllocationForecast item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
