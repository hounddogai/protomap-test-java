package com.acme.finance.credit.limitbreach.batch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a limit breach preference. */
public record LimitBreachPreferenceValidator(List<LimitBreachPreferenceRule> rules) {
    public List<String> validate(LimitBreachPreference item) {
        List<String> problems = new ArrayList<>();
        for (LimitBreachPreferenceRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LimitBreachPreference item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LimitBreachPreference> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LimitBreachPreference item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
