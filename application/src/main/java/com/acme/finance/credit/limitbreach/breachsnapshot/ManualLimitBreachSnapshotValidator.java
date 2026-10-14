package com.acme.finance.credit.limitbreach.breachsnapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a manual limit breach snapshot. */
public record ManualLimitBreachSnapshotValidator(List<ManualLimitBreachSnapshotRule> rules) {
    public List<String> validate(ManualLimitBreachSnapshot item) {
        List<String> problems = new ArrayList<>();
        for (ManualLimitBreachSnapshotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ManualLimitBreachSnapshot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ManualLimitBreachSnapshot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ManualLimitBreachSnapshot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
