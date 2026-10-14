package com.acme.finance.spendctl.purchasecard.snapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fallback purchase card snapshot. */
public record FallbackPurchaseCardSnapshotValidator(List<FallbackPurchaseCardSnapshotRule> rules) {
    public List<String> validate(FallbackPurchaseCardSnapshot item) {
        List<String> problems = new ArrayList<>();
        for (FallbackPurchaseCardSnapshotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FallbackPurchaseCardSnapshot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FallbackPurchaseCardSnapshot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FallbackPurchaseCardSnapshot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
