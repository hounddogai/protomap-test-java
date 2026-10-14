package com.acme.finance.investor.distribution.distributionmanifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a distribution entry. */
public record DistributionEntryValidator(List<DistributionEntryRule> rules) {
    public List<String> validate(DistributionEntry item) {
        List<String> problems = new ArrayList<>();
        for (DistributionEntryRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DistributionEntry item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DistributionEntry> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DistributionEntry item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
