package com.acme.finance.revrec.billing.target;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a default billing snapshot. */
public record DefaultBillingSnapshotValidator(List<DefaultBillingSnapshotRule> rules) {
    public List<String> validate(DefaultBillingSnapshot item) {
        List<String> problems = new ArrayList<>();
        for (DefaultBillingSnapshotRule rule : rules) {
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

    public void requireValid(DefaultBillingSnapshot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DefaultBillingSnapshot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DefaultBillingSnapshot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
