package com.acme.finance.credit.covenant.preference;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a covenant preference. */
public record CovenantPreferenceValidator(List<CovenantPreferenceRule> rules) {
    public List<String> validate(CovenantPreference item) {
        List<String> problems = new ArrayList<>();
        for (CovenantPreferenceRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CovenantPreference item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CovenantPreference> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CovenantPreference item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
