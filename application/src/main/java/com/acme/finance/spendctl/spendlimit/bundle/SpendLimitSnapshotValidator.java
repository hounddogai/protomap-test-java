package com.acme.finance.spendctl.spendlimit.bundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a spend limit snapshot. */
public record SpendLimitSnapshotValidator(List<SpendLimitSnapshotRule> rules) {
    public List<String> validate(SpendLimitSnapshot item) {
        List<String> problems = new ArrayList<>();
        for (SpendLimitSnapshotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SpendLimitSnapshot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SpendLimitSnapshot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SpendLimitSnapshot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
