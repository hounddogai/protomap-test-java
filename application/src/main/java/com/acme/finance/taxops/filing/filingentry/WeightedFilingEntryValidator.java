package com.acme.finance.taxops.filing.filingentry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted filing entry. */
public record WeightedFilingEntryValidator(List<WeightedFilingEntryRule> rules) {
    public List<String> validate(WeightedFilingEntry item) {
        List<String> problems = new ArrayList<>();
        for (WeightedFilingEntryRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedFilingEntry item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedFilingEntry> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedFilingEntry item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
