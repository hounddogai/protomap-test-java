package com.acme.finance.closeops.elimination.claim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a default elimination variance. */
public record DefaultEliminationVarianceValidator(List<DefaultEliminationVarianceRule> rules) {
    public List<String> validate(DefaultEliminationVariance item) {
        List<String> problems = new ArrayList<>();
        for (DefaultEliminationVarianceRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DefaultEliminationVariance item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DefaultEliminationVariance> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DefaultEliminationVariance item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
