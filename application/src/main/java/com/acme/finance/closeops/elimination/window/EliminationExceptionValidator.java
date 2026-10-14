package com.acme.finance.closeops.elimination.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a elimination exception. */
public record EliminationExceptionValidator(List<EliminationExceptionRule> rules) {
    public List<String> validate(EliminationException item) {
        List<String> problems = new ArrayList<>();
        for (EliminationExceptionRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(EliminationException item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<EliminationException> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (EliminationException item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
