package com.acme.finance.leasing.amortization.snapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a amortization snapshot. */
public record AmortizationSnapshotValidator(List<AmortizationSnapshotRule> rules) {
    public List<String> validate(AmortizationSnapshot item) {
        List<String> problems = new ArrayList<>();
        for (AmortizationSnapshotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AmortizationSnapshot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AmortizationSnapshot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AmortizationSnapshot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
