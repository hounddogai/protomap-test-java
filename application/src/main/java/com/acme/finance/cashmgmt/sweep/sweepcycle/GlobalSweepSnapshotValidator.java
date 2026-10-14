package com.acme.finance.cashmgmt.sweep.sweepcycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a global sweep snapshot. */
public record GlobalSweepSnapshotValidator(List<GlobalSweepSnapshotRule> rules) {
    public List<String> validate(GlobalSweepSnapshot item) {
        List<String> problems = new ArrayList<>();
        for (GlobalSweepSnapshotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(GlobalSweepSnapshot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<GlobalSweepSnapshot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (GlobalSweepSnapshot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
