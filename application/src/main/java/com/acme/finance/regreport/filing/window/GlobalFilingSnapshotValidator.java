package com.acme.finance.regreport.filing.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a global filing snapshot. */
public record GlobalFilingSnapshotValidator(List<GlobalFilingSnapshotRule> rules) {
    public List<String> validate(GlobalFilingSnapshot item) {
        List<String> problems = new ArrayList<>();
        for (GlobalFilingSnapshotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(GlobalFilingSnapshot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<GlobalFilingSnapshot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (GlobalFilingSnapshot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
