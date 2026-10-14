package com.acme.finance.fpna.variance.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a variance record. */
public record VarianceRecordValidator(List<VarianceRecordRule> rules) {
    public List<String> validate(VarianceRecord item) {
        List<String> problems = new ArrayList<>();
        for (VarianceRecordRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(VarianceRecord item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<VarianceRecord> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (VarianceRecord item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
