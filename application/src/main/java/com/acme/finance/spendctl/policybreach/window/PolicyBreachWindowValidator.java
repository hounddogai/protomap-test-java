package com.acme.finance.spendctl.policybreach.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a policy breach window. */
public record PolicyBreachWindowValidator(List<PolicyBreachWindowRule> rules) {
    public List<String> validate(PolicyBreachWindow item) {
        List<String> problems = new ArrayList<>();
        for (PolicyBreachWindowRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PolicyBreachWindow item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PolicyBreachWindow> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PolicyBreachWindow item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
