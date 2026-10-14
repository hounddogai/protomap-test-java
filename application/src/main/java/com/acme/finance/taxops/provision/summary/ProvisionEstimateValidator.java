package com.acme.finance.taxops.provision.summary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a provision estimate. */
public record ProvisionEstimateValidator(List<ProvisionEstimateRule> rules) {
    public List<String> validate(ProvisionEstimate item) {
        List<String> problems = new ArrayList<>();
        for (ProvisionEstimateRule rule : rules) {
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

    public void requireValid(ProvisionEstimate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ProvisionEstimate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ProvisionEstimate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
