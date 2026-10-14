package com.acme.finance.investor.distribution.distributionmanifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a distribution snapshot. */
public record DistributionSnapshotValidator(List<DistributionSnapshotRule> rules) {
    public List<String> validate(DistributionSnapshot item) {
        List<String> problems = new ArrayList<>();
        for (DistributionSnapshotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DistributionSnapshot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DistributionSnapshot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DistributionSnapshot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
