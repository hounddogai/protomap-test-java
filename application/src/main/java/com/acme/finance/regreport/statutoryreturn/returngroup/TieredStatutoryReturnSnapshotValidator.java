package com.acme.finance.regreport.statutoryreturn.returngroup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered statutory return snapshot. */
public record TieredStatutoryReturnSnapshotValidator(List<TieredStatutoryReturnSnapshotRule> rules) {
    public List<String> validate(TieredStatutoryReturnSnapshot item) {
        List<String> problems = new ArrayList<>();
        for (TieredStatutoryReturnSnapshotRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(TieredStatutoryReturnSnapshot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredStatutoryReturnSnapshot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredStatutoryReturnSnapshot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
