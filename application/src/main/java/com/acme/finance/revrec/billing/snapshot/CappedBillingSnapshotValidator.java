package com.acme.finance.revrec.billing.snapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capped billing snapshot. */
public record CappedBillingSnapshotValidator(List<CappedBillingSnapshotRule> rules) {
    public List<String> validate(CappedBillingSnapshot item) {
        List<String> problems = new ArrayList<>();
        for (CappedBillingSnapshotRule rule : rules) {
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

    public void requireValid(CappedBillingSnapshot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CappedBillingSnapshot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CappedBillingSnapshot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
