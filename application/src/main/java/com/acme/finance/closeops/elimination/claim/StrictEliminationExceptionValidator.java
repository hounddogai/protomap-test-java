package com.acme.finance.closeops.elimination.claim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict elimination exception. */
public record StrictEliminationExceptionValidator(List<StrictEliminationExceptionRule> rules) {
    public List<String> validate(StrictEliminationException item) {
        List<String> problems = new ArrayList<>();
        for (StrictEliminationExceptionRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StrictEliminationException item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictEliminationException> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictEliminationException item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
