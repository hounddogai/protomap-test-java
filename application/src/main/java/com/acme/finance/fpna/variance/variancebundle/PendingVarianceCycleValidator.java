package com.acme.finance.fpna.variance.variancebundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending variance cycle. */
public record PendingVarianceCycleValidator(List<PendingVarianceCycleRule> rules) {
    public List<String> validate(PendingVarianceCycle item) {
        List<String> problems = new ArrayList<>();
        for (PendingVarianceCycleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PendingVarianceCycle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingVarianceCycle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingVarianceCycle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
