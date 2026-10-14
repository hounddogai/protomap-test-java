package com.acme.finance.spendctl.policybreach.manualbreachwindow;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a legacy policy breach window. */
public record LegacyPolicyBreachWindowValidator(List<LegacyPolicyBreachWindowRule> rules) {
    public List<String> validate(LegacyPolicyBreachWindow item) {
        List<String> problems = new ArrayList<>();
        for (LegacyPolicyBreachWindowRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LegacyPolicyBreachWindow item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LegacyPolicyBreachWindow> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LegacyPolicyBreachWindow item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
