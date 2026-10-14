package com.acme.finance.closeops.elimination.policy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a elimination request. */
public record EliminationRequestValidator(List<EliminationRequestRule> rules) {
    public List<String> validate(EliminationRequest item) {
        List<String> problems = new ArrayList<>();
        for (EliminationRequestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(EliminationRequest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<EliminationRequest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (EliminationRequest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
