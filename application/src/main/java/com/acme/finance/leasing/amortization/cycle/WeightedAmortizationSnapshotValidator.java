package com.acme.finance.leasing.amortization.cycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted amortization snapshot. */
public record WeightedAmortizationSnapshotValidator(List<WeightedAmortizationSnapshotRule> rules) {
    public List<String> validate(WeightedAmortizationSnapshot item) {
        List<String> problems = new ArrayList<>();
        for (WeightedAmortizationSnapshotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedAmortizationSnapshot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedAmortizationSnapshot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedAmortizationSnapshot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
