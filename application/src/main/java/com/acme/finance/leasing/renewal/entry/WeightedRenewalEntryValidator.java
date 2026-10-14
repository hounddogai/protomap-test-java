package com.acme.finance.leasing.renewal.entry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted renewal entry. */
public record WeightedRenewalEntryValidator(List<WeightedRenewalEntryRule> rules) {
    public List<String> validate(WeightedRenewalEntry item) {
        List<String> problems = new ArrayList<>();
        for (WeightedRenewalEntryRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedRenewalEntry item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedRenewalEntry> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedRenewalEntry item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
