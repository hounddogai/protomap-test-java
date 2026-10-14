package com.acme.finance.spendctl.policybreach.assignment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a legacy policy breach cycle. */
public record LegacyPolicyBreachCycleValidator(List<LegacyPolicyBreachCycleRule> rules) {
    public List<String> validate(LegacyPolicyBreachCycle item) {
        List<String> problems = new ArrayList<>();
        for (LegacyPolicyBreachCycleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LegacyPolicyBreachCycle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LegacyPolicyBreachCycle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LegacyPolicyBreachCycle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
