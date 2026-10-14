package com.acme.finance.leasing.rightofuse.snapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a primary right of use snapshot. */
public record PrimaryRightOfUseSnapshotValidator(List<PrimaryRightOfUseSnapshotRule> rules) {
    public List<String> validate(PrimaryRightOfUseSnapshot item) {
        List<String> problems = new ArrayList<>();
        for (PrimaryRightOfUseSnapshotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PrimaryRightOfUseSnapshot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PrimaryRightOfUseSnapshot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PrimaryRightOfUseSnapshot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
