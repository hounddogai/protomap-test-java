package com.acme.finance.closeops.accrual.policy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a accrual snapshot. */
public record AccrualSnapshotValidator(List<AccrualSnapshotRule> rules) {
    public List<String> validate(AccrualSnapshot item) {
        List<String> problems = new ArrayList<>();
        for (AccrualSnapshotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AccrualSnapshot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AccrualSnapshot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AccrualSnapshot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
