package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a reconciliation profile. */
public record ReconciliationProfileValidator(List<ReconciliationProfileRule> rules) {
    public List<String> validate(ReconciliationProfile item) {
        List<String> problems = new ArrayList<>();
        for (ReconciliationProfileRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ReconciliationProfile item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ReconciliationProfile> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ReconciliationProfile item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
