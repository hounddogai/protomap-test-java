package com.acme.finance.investor.allocation.allocationvariance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a primary allocation variance. */
public record PrimaryAllocationVarianceValidator(List<PrimaryAllocationVarianceRule> rules) {
    public List<String> validate(PrimaryAllocationVariance item) {
        List<String> problems = new ArrayList<>();
        for (PrimaryAllocationVarianceRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(PrimaryAllocationVariance item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PrimaryAllocationVariance> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PrimaryAllocationVariance item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
