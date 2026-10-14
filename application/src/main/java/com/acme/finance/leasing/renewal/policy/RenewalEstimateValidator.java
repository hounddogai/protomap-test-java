package com.acme.finance.leasing.renewal.policy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a renewal estimate. */
public record RenewalEstimateValidator(List<RenewalEstimateRule> rules) {
    public List<String> validate(RenewalEstimate item) {
        List<String> problems = new ArrayList<>();
        for (RenewalEstimateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RenewalEstimate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RenewalEstimate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RenewalEstimate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
