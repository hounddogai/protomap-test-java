package com.acme.finance.closeops.elimination.preference;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a elimination preference. */
public record EliminationPreferenceValidator(List<EliminationPreferenceRule> rules) {
    public List<String> validate(EliminationPreference item) {
        List<String> problems = new ArrayList<>();
        for (EliminationPreferenceRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(EliminationPreference item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<EliminationPreference> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (EliminationPreference item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
