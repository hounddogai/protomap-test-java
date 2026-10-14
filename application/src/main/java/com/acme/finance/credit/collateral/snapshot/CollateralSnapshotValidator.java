package com.acme.finance.credit.collateral.snapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a collateral snapshot. */
public record CollateralSnapshotValidator(List<CollateralSnapshotRule> rules) {
    public List<String> validate(CollateralSnapshot item) {
        List<String> problems = new ArrayList<>();
        for (CollateralSnapshotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CollateralSnapshot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CollateralSnapshot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CollateralSnapshot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
