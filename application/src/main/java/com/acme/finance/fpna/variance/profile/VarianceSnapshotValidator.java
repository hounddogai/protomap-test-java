package com.acme.finance.fpna.variance.profile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a variance snapshot. */
public record VarianceSnapshotValidator(List<VarianceSnapshotRule> rules) {
    public List<String> validate(VarianceSnapshot item) {
        List<String> problems = new ArrayList<>();
        for (VarianceSnapshotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(VarianceSnapshot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<VarianceSnapshot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (VarianceSnapshot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
