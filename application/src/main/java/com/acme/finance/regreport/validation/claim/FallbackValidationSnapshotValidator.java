package com.acme.finance.regreport.validation.claim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fallback validation snapshot. */
public record FallbackValidationSnapshotValidator(List<FallbackValidationSnapshotRule> rules) {
    public List<String> validate(FallbackValidationSnapshot item) {
        List<String> problems = new ArrayList<>();
        for (FallbackValidationSnapshotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FallbackValidationSnapshot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FallbackValidationSnapshot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FallbackValidationSnapshot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
