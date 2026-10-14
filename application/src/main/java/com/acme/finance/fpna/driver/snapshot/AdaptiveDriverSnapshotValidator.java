package com.acme.finance.fpna.driver.snapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive driver snapshot. */
public record AdaptiveDriverSnapshotValidator(List<AdaptiveDriverSnapshotRule> rules) {
    public List<String> validate(AdaptiveDriverSnapshot item) {
        List<String> problems = new ArrayList<>();
        for (AdaptiveDriverSnapshotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AdaptiveDriverSnapshot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptiveDriverSnapshot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptiveDriverSnapshot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
