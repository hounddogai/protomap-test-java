package com.acme.finance.closeops.elimination.variance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending elimination exception. */
public record PendingEliminationExceptionValidator(List<PendingEliminationExceptionRule> rules) {
    public List<String> validate(PendingEliminationException item) {
        List<String> problems = new ArrayList<>();
        for (PendingEliminationExceptionRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PendingEliminationException item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingEliminationException> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingEliminationException item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
