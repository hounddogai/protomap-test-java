package com.acme.finance.cashmgmt.sweep.batch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a sweep batch. */
public record SweepBatchValidator(List<SweepBatchRule> rules) {
    public List<String> validate(SweepBatch item) {
        List<String> problems = new ArrayList<>();
        for (SweepBatchRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SweepBatch item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SweepBatch> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SweepBatch item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
