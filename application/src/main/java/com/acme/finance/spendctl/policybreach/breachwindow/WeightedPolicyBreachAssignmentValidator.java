package com.acme.finance.spendctl.policybreach.breachwindow;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted policy breach assignment. */
public record WeightedPolicyBreachAssignmentValidator(List<WeightedPolicyBreachAssignmentRule> rules) {
    public List<String> validate(WeightedPolicyBreachAssignment item) {
        List<String> problems = new ArrayList<>();
        for (WeightedPolicyBreachAssignmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedPolicyBreachAssignment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedPolicyBreachAssignment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedPolicyBreachAssignment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
