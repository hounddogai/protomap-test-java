package com.acme.finance.leasing.renewal.proposal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted renewal override. */
public record WeightedRenewalOverrideValidator(List<WeightedRenewalOverrideRule> rules) {
    public List<String> validate(WeightedRenewalOverride item) {
        List<String> problems = new ArrayList<>();
        for (WeightedRenewalOverrideRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedRenewalOverride item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedRenewalOverride> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedRenewalOverride item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
