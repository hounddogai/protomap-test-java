package com.acme.finance.credit.covenant.plan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a covenant snapshot. */
public record CovenantSnapshotValidator(List<CovenantSnapshotRule> rules) {
    public List<String> validate(CovenantSnapshot item) {
        List<String> problems = new ArrayList<>();
        for (CovenantSnapshotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CovenantSnapshot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CovenantSnapshot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CovenantSnapshot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
